package com.magaran.svalidator.play.binding

import scala.reflect.ClassTag

import com.magaran.svalidator.binding.binders.TypedBinder
import com.magaran.svalidator.validation.binding.BindingAndValidationResultWithoutData
import com.magaran.svalidator.validation.ResultWithoutData

/** Base class for validators that bind the instance from a Play
  * [[play.api.mvc.Request Request]] with body [[SourceContent]], and then validate the result without attaching
  * additional success data
  *
  * @tparam A The type of instance being bound and validated
  *
  * @see [[com.magaran.svalidator.play.bodyparsers.SourceContentBodyParser SourceContentBodyParser]]
  */
abstract class PlayBindingValidator[A: { TypedBinder, ClassTag }]
    extends EssentialPlayBindingValidator[A, ResultWithoutData, BindingAndValidationResultWithoutData[A]]
