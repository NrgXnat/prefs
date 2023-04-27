/*
 * prefs: org.nrg.prefs.tests.ToolServiceTests
 * XNAT http://www.xnat.org
 * Copyright (c) 2017, Washington University School of Medicine
 * All Rights Reserved
 *
 * Released under the Simplified BSD.
 */

package org.nrg.prefs.tests;

import com.google.common.collect.Lists;
import lombok.extern.slf4j.Slf4j;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.nrg.prefs.configuration.PreferenceServiceTestsConfiguration;
import org.nrg.prefs.entities.Tool;
import org.nrg.prefs.services.NrgPreferenceService;
import org.nrg.prefs.services.ToolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Tests the NRG Hibernate tool service. This is a sanity test of the plumbing for the tool entity management. All
 * end-use operations should use an implementation of the {@link NrgPreferenceService} interface.
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = PreferenceServiceTestsConfiguration.class)
@Rollback
@Transactional
@Slf4j
public class ToolServiceTests {
    private ToolService _service;

    public ToolServiceTests() {
        log.info("Creating test class");
    }

    @Autowired
    public void setToolService(final ToolService service) {
        _service = service;
    }

    @Before
    public void initialize() {
        log.info("Initializing test class");
    }

    @After
    public void teardown() {
        log.info("Tearing down test class");
    }

    @Test
    public void testSimpleTool() {
        final Tool tool = _service.newEntity();
        tool.setToolId("tool1");
        tool.setToolName("Tool 1");
        tool.setToolDescription("This is the first tool of them all!");
        _service.create(tool);

        final List<Tool>  tools   = Lists.newArrayList();
        final Set<String> toolIds = _service.getToolIds();
        for (final String toolId : toolIds) {
            tools.add(_service.getByToolId(toolId));
        }
        assertTrue(tools.size() > 0);

        final Tool retrieved = _service.getByToolId(tool.getToolId());
        assertEquals("tool1", retrieved.getToolId());
        assertEquals("Tool 1", retrieved.getToolName());
        assertEquals("This is the first tool of them all!", retrieved.getToolDescription());

    }
}
