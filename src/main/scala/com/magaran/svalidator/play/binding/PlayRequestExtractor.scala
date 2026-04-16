package com.magaran.svalidator.play.binding

import com.magaran.svalidator.binding.BindingContext
import com.magaran.svalidator.binding.ValuesMap
import play.api.mvc.*

/** Provides a way to extract a [[com.magaran.svalidator.binding.ValuesMap]] and a
  * [[com.magaran.svalidator.binding.BindingContext]] from a Play
  * [[play.api.mvc.RequestHeader RequestHeader]] or [[play.api.mvc.Request]] with body [[SourceContent]],
  * respectively
  */
trait PlayRequestExtractor {

  /** Extracts a [[com.magaran.svalidator.binding.ValuesMap]] from a Play
    * [[play.api.mvc.RequestHeader RequestHeader]] and a [[play.api.mvc.AnyContent AnyContent]]
    *
    * @param requestHeader The request header
    * @param content       The request body
    * @return The extracted values map
    */
  def extractValuesMapUsing(requestHeader: RequestHeader, content: AnyContent): ValuesMap

  /** Extracts a [[com.magaran.svalidator.binding.BindingContext]] from a Play [[play.api.mvc.Request Request]] with body [[SourceContent]]
    *
    * @param request The request
    * @return The extracted binding context
    */
  def extractBindingContextFromRequest(request: Request[SourceContent]): BindingContext
}

object PlayRequestExtractor {

  /** Default implementation of [[PlayRequestExtractor]] that extracts values from the query string and the body of a
    * form url encoded request (or data parts of a multipart form data), and provides an empty [[com.magaran.svalidator.binding.BindingContext]]
    */
  object Default extends PlayRequestExtractor {

    override def extractValuesMapUsing(requestHeader: RequestHeader, content: AnyContent): ValuesMap = {
      val queryString = requestHeader.queryString
      val formUrlEncodedBody = content match {
        case AnyContentAsFormUrlEncoded(data)                 => data
        case AnyContentAsMultipartFormData(multipartFormData) => multipartFormData.dataParts
        case _                                                => Map.empty[String, Seq[String]]
      }
      val allKeys = queryString.keySet ++ formUrlEncodedBody.keySet
      ValuesMap(allKeys.map { key =>
        key -> (formUrlEncodedBody.getOrElse(key, Nil) ++ queryString.getOrElse(key, Nil))
      }.toMap)
    }

    override def extractBindingContextFromRequest(request: Request[SourceContent]): BindingContext =
      BindingContext.empty
  }

}
