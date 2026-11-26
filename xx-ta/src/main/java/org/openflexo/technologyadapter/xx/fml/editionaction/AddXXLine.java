/**
 * 
 * Copyright (c) 2018, Openflexo
 * 
 * This file is part of OpenflexoTechnologyAdapter, a component of the software infrastructure 
 * developed at Openflexo.
 * 
 * 
 * Openflexo is dual-licensed under the European Union Public License (EUPL, either 
 * version 1.1 of the License, or any later version ), which is available at 
 * https://joinup.ec.europa.eu/software/page/eupl/licence-eupl
 * and the GNU General Public License (GPL, either version 3 of the License, or any 
 * later version), which is available at http://www.gnu.org/licenses/gpl.html .
 * 
 * You can redistribute it and/or modify under the terms of either of these licenses
 * 
 * If you choose to redistribute it and/or modify under the terms of the GNU GPL, you
 * must include the following additional permission.
 *
 *          Additional permission under GNU GPL version 3 section 7
 *
 *          If you modify this Program, or any covered work, by linking or 
 *          combining it with software containing parts covered by the terms 
 *          of EPL 1.0, the licensors of this Program grant you additional permission
 *          to convey the resulting work. * 
 * 
 * This software is distributed in the hope that it will be useful, but WITHOUT ANY 
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A 
 * PARTICULAR PURPOSE. 
 *
 * See http://www.openflexo.org/license.html for details.
 * 
 * 
 * Please contact Openflexo (openflexo-contacts@openflexo.org)
 * or visit www.openflexo.org if you need additional information.
 * 
 */

package org.openflexo.technologyadapter.xx.fml.editionaction;

import java.lang.reflect.Type;
import java.util.logging.Logger;

import org.openflexo.connie.DataBinding;
import org.openflexo.foundation.fml.annotations.FML;
import org.openflexo.foundation.fml.annotations.FMLAttribute;
import org.openflexo.foundation.fml.rt.RunTimeEvaluationContext;
import org.openflexo.foundation.fml.rt.error.FMLEvaluation;
import org.openflexo.foundation.fml.rt.error.FMLExecutionException;
import org.openflexo.foundation.fml.rt.error.FMLNullReferenceError;
import org.openflexo.foundation.fml.rt.error.FMLTechnologyError;
import org.openflexo.foundation.fml.validation.BindingIsRequiredAndMustBeValid;
import org.openflexo.pamela.annotations.DefineValidationRule;
import org.openflexo.pamela.annotations.Getter;
import org.openflexo.pamela.annotations.ImplementationClass;
import org.openflexo.pamela.annotations.ModelEntity;
import org.openflexo.pamela.annotations.PropertyIdentifier;
import org.openflexo.pamela.annotations.Setter;
import org.openflexo.technologyadapter.xx.XXModelSlot;
import org.openflexo.technologyadapter.xx.model.XXLine;
import org.openflexo.technologyadapter.xx.model.XXText;

/**
 * Edition action inserting a line in an {@link XXText}: {@code XX::AddXXLine(lineNumber=2, value="new line") in (text)}.<br>
 * The line is inserted before the line of index {@code lineNumber} (0 is the first line, the number of lines appends it); the following
 * lines are shifted. Without {@code value}, the line is empty.<br>
 * A null text or a null index is an {@link FMLNullReferenceError}, an index outside the text an {@link FMLTechnologyError}.
 * 
 * @author sylvain
 */
@ModelEntity
@ImplementationClass(AddXXLine.AddXXLineImpl.class)
@FML("AddXXLine")
public interface AddXXLine extends XXAction<XXLine> {

	@PropertyIdentifier(type = DataBinding.class)
	public static final String LINE_NUMBER_KEY = "lineNumber";
	@PropertyIdentifier(type = DataBinding.class)
	public static final String VALUE_KEY = "value";

	/**
	 * Index at which the line is inserted
	 */
	@Getter(value = LINE_NUMBER_KEY)
	@FMLAttribute(value = LINE_NUMBER_KEY, required = true, description = "<html>index of the new line in the text</html>")
	public DataBinding<Integer> getLineNumber();

	@Setter(LINE_NUMBER_KEY)
	public void setLineNumber(DataBinding<Integer> lineNumber);

	/**
	 * Text of the inserted line (optional: an empty line when not set)
	 */
	@Getter(value = VALUE_KEY)
	@FMLAttribute(value = VALUE_KEY, required = false, description = "<html>text of the new line (an empty line when not set)</html>")
	public DataBinding<String> getValue();

	@Setter(VALUE_KEY)
	public void setValue(DataBinding<String> value);

	public static abstract class AddXXLineImpl extends TechnologySpecificActionDefiningReceiverImpl<XXModelSlot, XXText, XXLine>
			implements AddXXLine {

		@SuppressWarnings("unused")
		private static final Logger logger = Logger.getLogger(AddXXLine.class.getPackage().getName());

		private DataBinding<Integer> lineNumber;
		private DataBinding<String> value;

		@Override
		public Type getAssignableType() {
			return XXLine.class;
		}

		@Override
		public XXLine execute(RunTimeEvaluationContext evaluationContext) throws FMLExecutionException {

			XXText text = getReceiver(evaluationContext);
			if (text == null) {
				throw new FMLNullReferenceError("Cannot add a line in a null text");
			}

			Integer index = FMLEvaluation.evaluate(getLineNumber(), evaluationContext, this);
			if (index == null) {
				throw new FMLNullReferenceError("Adding a line requires the index of the line");
			}
			if (index < 0 || index > text.getLines().size()) {
				throw new FMLTechnologyError(
						"Cannot add a line at index " + index + ": the text has " + text.getLines().size() + " lines");
			}

			String lineValue = getValue().isSet() ? FMLEvaluation.evaluate(getValue(), evaluationContext, this) : null;

			XXLine line = text.insertLine(lineValue != null ? lineValue : "", index);
			text.setIsModified();
			return line;
		}

		@Override
		public DataBinding<Integer> getLineNumber() {
			if (lineNumber == null) {
				lineNumber = new DataBinding<>(this, Integer.class, DataBinding.BindingDefinitionType.GET);
				lineNumber.setBindingName(LINE_NUMBER_KEY);
			}
			return lineNumber;
		}

		@Override
		public void setLineNumber(DataBinding<Integer> lineNumber) {
			if (lineNumber != null) {
				lineNumber.setOwner(this);
				lineNumber.setDeclaredType(Integer.class);
				lineNumber.setBindingDefinitionType(DataBinding.BindingDefinitionType.GET);
				lineNumber.setBindingName(LINE_NUMBER_KEY);
			}
			this.lineNumber = lineNumber;
		}

		@Override
		public DataBinding<String> getValue() {
			if (value == null) {
				value = new DataBinding<>(this, String.class, DataBinding.BindingDefinitionType.GET);
				value.setBindingName(VALUE_KEY);
			}
			return value;
		}

		@Override
		public void setValue(DataBinding<String> value) {
			if (value != null) {
				value.setOwner(this);
				value.setDeclaredType(String.class);
				value.setBindingDefinitionType(DataBinding.BindingDefinitionType.GET);
				value.setBindingName(VALUE_KEY);
			}
			this.value = value;
		}

	}

	@DefineValidationRule
	public static class LineNumberBindingIsRequiredAndMustBeValid extends BindingIsRequiredAndMustBeValid<AddXXLine> {
		public LineNumberBindingIsRequiredAndMustBeValid() {
			super("'lineNumber'_binding_is_required_and_must_be_valid", AddXXLine.class);
		}

		@Override
		public DataBinding<Integer> getBinding(AddXXLine object) {
			return object.getLineNumber();
		}

	}

}
