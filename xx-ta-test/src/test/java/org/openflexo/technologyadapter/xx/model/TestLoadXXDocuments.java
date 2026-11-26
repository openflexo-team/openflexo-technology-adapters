package org.openflexo.technologyadapter.xx.model;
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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.Collection;
import java.util.logging.Logger;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.openflexo.foundation.resource.FlexoResourceCenter;
import org.openflexo.technologyadapter.xx.AbstractXXTest;
import org.openflexo.technologyadapter.xx.XXTechnologyAdapter;
import org.openflexo.technologyadapter.xx.model.XXText;
import org.openflexo.technologyadapter.xx.rm.XXTextResource;
import org.openflexo.technologyadapter.xx.rm.XXTextResourceRepository;
import org.openflexo.test.OrderedRunner;
import org.openflexo.test.TestOrder;

/**
 * Loading of the XX texts of the test resource center: every text of every repository loads, and Test1.txt has its five lines.
 */
@RunWith(OrderedRunner.class)
public class TestLoadXXDocuments extends AbstractXXTest {
	protected static final Logger logger = Logger.getLogger(TestLoadXXDocuments.class.getPackage().getName());

	@Test
	@TestOrder(1)
	public void testInitializeServiceManager() throws Exception {
		instanciateTestServiceManager(XXTechnologyAdapter.class);
	}

	@Test
	@TestOrder(3)
	public void testXXLoading() throws Exception {
		XXTechnologyAdapter technologicalAdapter = serviceManager.getTechnologyAdapterService()
				.getTechnologyAdapter(XXTechnologyAdapter.class);

		for (FlexoResourceCenter<?> resourceCenter : serviceManager.getResourceCenterService().getResourceCenters()) {
			XXTextResourceRepository<?> repository = technologicalAdapter.getXXResourceRepository(resourceCenter);
			assertNotNull(repository);
			Collection<XXTextResource> documents = repository.getAllResources();
			for (XXTextResource docResource : documents) {
				docResource.loadResourceData();
				assertNotNull(docResource.getURI(), docResource.getLoadedResourceData());
			}
		}
	}

	@Test
	@TestOrder(4)
	public void testXXContents() throws Exception {
		XXText text = getXXText("Test1.txt");
		assertEquals(5, text.getLines().size());
		assertEquals("This", text.getLines().get(0).getValue());
		assertEquals("is", text.getLines().get(1).getValue());
		assertEquals("a", text.getLines().get(2).getValue());
		assertEquals("test", text.getLines().get(3).getValue());
		assertEquals("file", text.getLines().get(4).getValue());
		assertEquals(4, text.getLines().get(4).getIndex());
	}
}
