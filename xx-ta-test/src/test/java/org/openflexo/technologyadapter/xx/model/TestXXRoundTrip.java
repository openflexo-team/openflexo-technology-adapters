/**
 * 
 * Copyright (c) 2026, Openflexo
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

package org.openflexo.technologyadapter.xx.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;

import org.junit.Test;
import org.openflexo.foundation.resource.DirectoryResourceCenter;
import org.openflexo.foundation.test.OpenflexoTestCase;
import org.openflexo.technologyadapter.xx.XXTechnologyAdapter;
import org.openflexo.technologyadapter.xx.rm.XXTextResource;

/**
 * Save round trip of an XX text: create, change, save, unload, reload from the file, compare. Works in a new resource center of its own,
 * so that no file of the test resource center is ever written.<br>
 * A new technology adapter copies this class for each resource type it can write.
 */
public class TestXXRoundTrip extends OpenflexoTestCase {

	@Test
	public void testCreateChangeSaveReload() throws Exception {
		instanciateTestServiceManager(XXTechnologyAdapter.class);
		XXTechnologyAdapter ta = serviceManager.getTechnologyAdapterService().getTechnologyAdapter(XXTechnologyAdapter.class);
		DirectoryResourceCenter rc = makeNewDirectoryResourceCenter();

		File file = new File(rc.getRootDirectory(), "RoundTrip.txt");
		XXTextResource resource = ta.getXXResourceFactory().makeResource(file, rc, true);
		assertNotNull(resource);
		XXText text = resource.getResourceData();
		assertEquals(0, text.getLines().size());

		text.insertLine("first", 0);
		text.insertLine("third", 1);
		text.insertLine("second", 1);
		assertEquals(Arrays.asList(0, 1, 2), Arrays.asList(text.getLines().get(0).getIndex(), text.getLines().get(1).getIndex(),
				text.getLines().get(2).getIndex()));
		resource.save();
		assertFalse(resource.isModified());
		assertEquals(Arrays.asList("first", "second", "third"), Files.readAllLines(file.toPath(), StandardCharsets.UTF_8));

		resource.unloadResourceData(false);
		XXText reloaded = resource.loadResourceData();
		assertEquals(3, reloaded.getLines().size());
		assertEquals("first", reloaded.getLines().get(0).getValue());
		assertEquals("second", reloaded.getLines().get(1).getValue());
		assertEquals("third", reloaded.getLines().get(2).getValue());
		assertEquals(2, reloaded.getLines().get(2).getIndex());
	}

}
