package com.magaran.svalidator.play.binding

import com.magaran.svalidator.validation.Localizer
import play.api.mvc.MessagesRequest

/** Localizer that uses a Play [[play.api.mvc.MessagesRequest MessagesRequest]] and it's
  * [[play.api.i18n.MessagesApi MessagesApi]] to provide localization for error messages of validation
  *
  * @param request The request to use for localization
  */
final class MessagesRequestLocalizer(request: MessagesRequest[?]) extends Localizer {
  override def localize(messageKey: String): String = request.messages(messageKey)
}

object MessagesRequestLocalizer {

  /** Creates a new instance of the localizer using the given request
    *
    * @param request The request to use for localization
    */
  def apply(request: MessagesRequest[?]): MessagesRequestLocalizer = new MessagesRequestLocalizer(request)
}
