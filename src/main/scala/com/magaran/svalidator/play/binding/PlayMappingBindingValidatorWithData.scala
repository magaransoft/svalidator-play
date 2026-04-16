package com.magaran.svalidator.play.binding

import com.magaran.svalidator.validation.binding.BindingAndValidationResultWithSuccessData
import com.magaran.svalidator.validation.ResultWithSuccessData

/** Base class for validators that bind the instance from a Play
  * [[play.api.mvc.Request Request]] with body [[SourceContent]], map it, and then validate the result and attach
  * additional success data
  *
  * @tparam A The type of instance being bound and validated
  * @tparam B The type of success data being attached to the validation result
  *
  * @see [[com.magaran.svalidator.play.bodyparsers.SourceContentBodyParser SourceContentBodyParser]]
  */
abstract class PlayMappingBindingValidatorWithData[A, B]
    extends EssentialPlayMappingBindingValidator[
      A,
      ResultWithSuccessData[B],
      BindingAndValidationResultWithSuccessData[A, B]
    ]
