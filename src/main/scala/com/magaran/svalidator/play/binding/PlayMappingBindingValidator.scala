package com.magaran.svalidator.play.binding

import com.magaran.svalidator.validation.binding.BindingAndValidationResultWithoutData
import com.magaran.svalidator.validation.ResultWithoutData

/** Base class for validators that bind the instance from a Play
  * [[play.api.mvc.Request Request]] with body [[SourceContent]], map it, and then validate the result without attaching
  * additional success data
  *
  * @tparam A The type of instance being bound and validated
  *
  * @see [[com.magaran.svalidator.play.bodyparsers.SourceContentBodyParser SourceContentBodyParser]]
  */
abstract class PlayMappingBindingValidator[A]
    extends EssentialPlayMappingBindingValidator[A, ResultWithoutData, BindingAndValidationResultWithoutData[A]]
