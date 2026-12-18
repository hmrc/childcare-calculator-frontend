/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.childcarecalculatorfrontend.forms.formatters

import play.api.data.Form
import play.api.data.Forms.*
import play.api.data.format.Formatter
import uk.gov.hmrc.childcarecalculatorfrontend.forms.FormErrorHelper

trait IncomeFormatter extends FormErrorHelper {

  val minValue: Double
  val maxValue: Double

  val missingErrorKey: String
  val invalidValueErrorKey: String
  val moreThanTwoDecimalErrorKey: String

  protected def formatter(
      missingErrorKey: String,
      invalidValueErrorKey: String,
      moreThanTwoDecimalErrorKey: String
  ): Formatter[BigDecimal] =
    DecimalFormatter(missingErrorKey, invalidValueErrorKey, moreThanTwoDecimalErrorKey).withRange(
      minValue = minValue,
      maxValue = maxValue,
      tooLowErrorKey = invalidValueErrorKey,
      tooHighErrorKey = invalidValueErrorKey
    )

  def apply(
      missingErrorKey: String = missingErrorKey,
      invalidValueErrorKey: String = invalidValueErrorKey,
      moreThanTwoDecimalErrorKey: String = moreThanTwoDecimalErrorKey
  ): Form[BigDecimal] =
    Form(single("value" -> of(formatter(missingErrorKey, invalidValueErrorKey, moreThanTwoDecimalErrorKey))))

}
