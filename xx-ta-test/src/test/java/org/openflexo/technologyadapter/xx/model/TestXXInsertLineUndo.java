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
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.openflexo.foundation.action.FlexoUndoManager;
import org.openflexo.pamela.undo.CompoundEdit;
import org.openflexo.technologyadapter.xx.AbstractXXTest;
import org.openflexo.technologyadapter.xx.XXTechnologyAdapter;

/**
 * Undoing the insertion of a line gives back the text as it was: an insertion is made of PAMELA edits only, and the index of a line is
 * its position. (The text is changed in memory only: nothing is saved.)
 */
public class TestXXInsertLineUndo extends AbstractXXTest {

	@Test
	public void undoInsertLine() throws Exception {
		instanciateTestServiceManager(XXTechnologyAdapter.class);
		XXText text = getXXText("Test1.txt");
		FlexoUndoManager undoManager = (FlexoUndoManager) serviceManager.getEditingContext().getUndoManager();

		CompoundEdit edit = undoManager.startRecording("insert a line");
		XXLine inserted = text.insertLine("inserted", 1);
		undoManager.stopRecording(edit);
		assertEquals(6, text.getLines().size());
		assertEquals(1, inserted.getIndex());
		assertEquals("is", text.getLines().get(2).getValue());
		assertEquals(2, text.getLines().get(2).getIndex());

		assertTrue(undoManager.canUndo());
		undoManager.undo();
		assertEquals(text.getContents(), 5, text.getLines().size());
		String[] expected = { "This", "is", "a", "test", "file" };
		for (int i = 0; i < expected.length; i++) {
			assertEquals(expected[i], text.getLines().get(i).getValue());
			assertEquals(i, text.getLines().get(i).getIndex());
		}
	}

}
