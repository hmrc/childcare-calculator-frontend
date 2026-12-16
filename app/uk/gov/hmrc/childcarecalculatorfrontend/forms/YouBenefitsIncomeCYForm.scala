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

package uk.gov.hmrc.childcarecalculatorfrontend.forms

import play.api.data.Form
import play.api.data.Forms.*
import play.api.data.format.Formatter
import uk.gov.hmrc.childcarecalculatorfrontend.forms.formatters.DecimalFormatter
import uk.gov.hmrc.childcarecalculatorfrontend.utils.ChildcareConstants.*

object YouBenefitsIncomeCYForm extends FormErrorHelper {

  private def youBenefitsIncomeCYFormatter(
      missingErrorKey: String,
      invalidValueErrorKey: String,
      moreThanTwoDecimalErrorKey: String
  ): Formatter[BigDecimal] =
    DecimalFormatter(
      missingErrorKey = missingErrorKey,
      invalidValueErrorKey = invalidValueErrorKey,
      moreThanTwoDecimalErrorKey
    )

  def apply(): Form[BigDecimal] =
    Form(
      single(
        "value" -> of(
          youBenefitsIncomeCYFormatter(
            youBenefitsIncomeCYRequiredErrorKey,
            youBenefitsIncomeCYInvalidErrorKey,
            youBenefitsIncomeCYMoreThanTwoDecimalErrorKey
          )
        )
          .verifying(maximumValue[BigDecimal](9999.99, youBenefitsIncomeCYInvalidErrorKey))
          .verifying(minimumValue[BigDecimal](1, youBenefitsIncomeCYInvalidErrorKey))
      )
    )

}
