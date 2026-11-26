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

import java.util.logging.Logger;

import org.openflexo.foundation.fml.annotations.DeclareModelSlots;
import org.openflexo.foundation.fml.annotations.DeclareResourceFactories;
import org.openflexo.foundation.resource.FlexoResourceCenter;
import org.openflexo.foundation.technologyadapter.TechnologyAdapter;
import org.openflexo.technologyadapter.xx.fml.binding.XXBindingFactory;
import org.openflexo.technologyadapter.xx.rm.XXTextResourceFactory;
import org.openflexo.technologyadapter.xx.rm.XXTextResourceRepository;

/**
 * The XX technology adapter: the template that every new technology adapter is copied from.<br>
 * 
 * It connects FML to a plain text file ({@link org.openflexo.technologyadapter.xx.model.XXText}), whose lines
 * ({@link org.openflexo.technologyadapter.xx.model.XXLine}) are played by a role, read by fetch requests and inserted by an edition
 * action, all declared on {@link XXModelSlot}. The resources are found and built by {@link XXTextResourceFactory}.<br>
 * 
 * A technology defining its own types for FML (types parameterized by a metamodel, for instance) declares them here with
 * {@code @DeclareTechnologySpecificTypes}, as the XML technology adapter does.
 * 
 * @author sylvain
 * 
 */
@DeclareModelSlots({ XXModelSlot.class })
@DeclareResourceFactories({ XXTextResourceFactory.class })
public class XXTechnologyAdapter extends TechnologyAdapter<XXTechnologyAdapter> {

	private static final Logger logger = Logger.getLogger(XXTechnologyAdapter.class.getPackage().getName());

	private static final XXBindingFactory BINDING_FACTORY = new XXBindingFactory();

	@Override
	public String getName() {
		return "XX technology adapter";
	}

	@Override
	protected String getLocalizationDirectory() {
		return "FlexoLocalization/XXTechnologyAdapter";
	}

	@Override
	public void ensureAllRepositoriesAreCreated(FlexoResourceCenter<?> rc) {
		super.ensureAllRepositoriesAreCreated(rc);
		getXXResourceRepository(rc);

	}

	@Override
	public <I> boolean isIgnorable(FlexoResourceCenter<I> resourceCenter, I contents) {
		logger.fine("isIgnorable called for " + contents);
		return false;
	}

	@Override
	public XXBindingFactory getTechnologyAdapterBindingFactory() {
		return BINDING_FACTORY;
	}

	@Override
	public String getIdentifier() {
		return "XX";
	}

	public XXTextResourceFactory getXXResourceFactory() {
		return getResourceFactory(XXTextResourceFactory.class);
	}

	@SuppressWarnings("unchecked")
	public <I> XXTextResourceRepository<I> getXXResourceRepository(FlexoResourceCenter<I> resourceCenter) {
		XXTextResourceRepository<I> returned = resourceCenter.retrieveRepository(XXTextResourceRepository.class, this);
		if (returned == null) {
			returned = XXTextResourceRepository.instanciateNewRepository(this, resourceCenter);
			// Another thread may have registered one meanwhile: use the registered one (CORE-D-25)
			returned = resourceCenter.registerRepository(returned, XXTextResourceRepository.class, this);
		}
		return returned;
	}

}
