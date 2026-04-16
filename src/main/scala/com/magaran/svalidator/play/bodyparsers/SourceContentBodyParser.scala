package com.magaran.svalidator.play.bodyparsers

import scala.concurrent.ExecutionContext

import com.magaran.svalidator.binding.JsonCursor
import com.magaran.svalidator.play.binding.PlayRequestExtractor
import com.magaran.svalidator.play.binding.SourceContent
import org.apache.pekko.util.ByteString
import play.api.libs.streams.Accumulator
import play.api.mvc.*

/** Body parser that creates bodies of type [[com.magaran.svalidator.play.binding.SourceContent SourceContent]] for requests.
  *
  * For use with [[com.magaran.svalidator.play.binding.PlayBindingValidator PlayBindingValidator]] and
  * [[com.magaran.svalidator.play.binding.PlayBindingValidatorWithData PlayBindingValidatorWithData]]
  *
  * @param parsers Play's [[play.api.mvc.PlayBodyParsers]] provided by their controller components
  * @param context Execution context for the parser
  * @param playRequestExtractor Extractor used to build a [[com.magaran.svalidator.binding.ValuesMap ValuesMap]]
  *                             from the request if necessary
  */
final class SourceContentBodyParser(parsers: PlayBodyParsers)(
  using context: ExecutionContext,
  playRequestExtractor: PlayRequestExtractor
) extends BodyParser[SourceContent] {

  override def apply(requestHeader: RequestHeader): Accumulator[ByteString, Either[Result, SourceContent]] = {
    if (requestHeader.contentType.contains("text/json") || requestHeader.contentType.contains("application/json")) {
      parsers.tolerantText
        .apply(requestHeader)
        .map {
          case Left(result) => Left(result)
          case Right(value) =>
            Right(new SourceContent(JsonCursor(value).fold(x => x, x => x), content = AnyContentAsText(value)))
        }
    } else {
      parsers.anyContent.apply(requestHeader) map {
        case Left(result) => Left(result)
        case Right(content) =>
          val source = content match {
            case AnyContentAsJson(json) => JsonCursor(json.toString()).fold(identity, identity)
            case AnyContentAsMultipartFormData(_) | AnyContentAsText(_) | AnyContentAsEmpty |
                AnyContentAsFormUrlEncoded(_) | AnyContentAsRaw(_) | AnyContentAsXml(_) =>
              playRequestExtractor.extractValuesMapUsing(requestHeader, content)
          }
          Right(new SourceContent(source, content))
      }
    }

  }
}
