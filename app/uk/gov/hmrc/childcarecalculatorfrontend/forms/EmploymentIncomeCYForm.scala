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

import javax.inject.{Inject, Singleton}

import play.api.data.Form
import play.api.data.Forms.*
import uk.gov.hmrc.childcarecalculatorfrontend.config.FrontendAppConfig
import uk.gov.hmrc.childcarecalculatorfrontend.models.EmploymentIncomeCY
import uk.gov.hmrc.childcarecalculatorfrontend.utils.ChildcareConstants.*

@Singleton
class EmploymentIncomeCYForm @Inject() (appConfig: FrontendAppConfig) extends FormErrorHelper {

  val minValue: Double = appConfig.minEmploymentIncome
  val maxValue: Double = appConfig.maxEmploymentIncome

  def apply(): Form[EmploymentIncomeCY] = Form(
    mapping(
      "parentEmploymentIncomeCY" ->
        decimal(
          "parentEmploymentIncomeCY.error.blank",
          parentEmploymentIncomeInvalidErrorKey,
          "parentEmploymentIncomeCY.error.moreThanTwoDecimal"
        )
          .verifying(minimumValue[BigDecimal](minValue, parentEmploymentIncomeInvalidErrorKey))
          .verifying(maximumValue[BigDecimal](maxValue, parentEmploymentIncomeInvalidErrorKey)),
      "partnerEmploymentIncomeCY" ->
        decimal(
          "partnerEmploymentIncomeCY.error.blank",
          partnerEmploymentIncomeInvalidErrorKey,
          "partnerEmploymentIncomeCY.error.moreThanTwoDecimal"
        )
          .verifying(minimumValue[BigDecimal](minValue, partnerEmploymentIncomeInvalidErrorKey))
          .verifying(maximumValue[BigDecimal](maxValue, partnerEmploymentIncomeInvalidErrorKey))
    )(EmploymentIncomeCY.apply)(x => Some(Tuple.fromProductTyped(x)))
  )

}
