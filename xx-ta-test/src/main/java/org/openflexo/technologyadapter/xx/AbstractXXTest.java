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

package org.openflexo.technologyadapter.xx;

import static org.junit.Assert.assertNotNull;

import java.util.logging.Logger;

import org.openflexo.foundation.resource.FlexoResource;
import org.openflexo.foundation.resource.FlexoResourceCenter;
import org.openflexo.foundation.test.OpenflexoProjectAtRunTimeTestCase;
import org.openflexo.technologyadapter.xx.model.XXText;
import org.openflexo.technologyadapter.xx.rm.XXTextResource;

/**
 * Common helpers of the XX tests: find a text of the test resource center {@code http://openflexo.org/xx-test} by its name.
 */
public abstract class AbstractXXTest extends OpenflexoProjectAtRunTimeTestCase {
	protected static final Logger logger = Logger.getLogger(AbstractXXTest.class.getPackage().getName());

	public static final String TEST_RESOURCE_CENTER_URI = "http://openflexo.org/xx-test";

	protected XXTextResource getXXResource(String documentName, FlexoResourceCenter<?> resourceCenter) {
		String documentURI = resourceCenter.getDefaultBaseURI() + "/TestResourceCenter/XX/" + documentName;
		XXTextResource documentResource = (XXTextResource) serviceManager.getResourceManager().getResource(documentURI, null, XXText.class);
		if (documentResource == null) {
			StringBuilder known = new StringBuilder();
			for (FlexoResource<?> r : serviceManager.getResourceManager().getRegisteredResources()) {
				known.append("\n  ").append(r.getURI());
			}
			logger.warning("Cannot find document resource " + documentURI + ", registered resources:" + known);
		}
		assertNotNull("No resource " + documentURI, documentResource);
		return documentResource;
	}

	protected XXTextResource getXXResource(String documentName) {
		FlexoResourceCenter<?> resourceCenter = serviceManager.getResourceCenterService().getFlexoResourceCenter(TEST_RESOURCE_CENTER_URI);
		return getXXResource(documentName, resourceCenter);
	}

	protected XXText getXXText(String documentName) throws Exception {
		XXText document = getXXResource(documentName).getResourceData();
		assertNotNull(document);
		return document;
	}

}
