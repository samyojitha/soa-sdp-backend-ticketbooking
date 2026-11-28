package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.klef.ms.sdp.dto.ShowResponse;
import com.klef.ms.sdp.repository.ShowRepository;
import com.klef.ms.sdp.service.ShowService;

@SpringBootTest(properties = {
    "eureka.client.enabled=false",
    "spring.cloud.discovery.enabled=false",
    "spring.jpa.hibernate.ddl-auto=validate"
})
@Transactional
public class ShowServiceIntegrationTest {

    @Autowired
    private ShowService showService;

    @Autowired
    private ShowRepository repository;

    @Test
    void testServiceInjection() {

        assertNotNull(showService);

        System.out.println(
            "Show Service Loaded Successfully"
        );
    }

    @Test
    void testGetAllShows() {

        List<ShowResponse> shows =
                showService.getAllShows();

        assertNotNull(shows);
        assertFalse(shows.isEmpty());

        System.out.println("Total Shows: " + shows.size());
    }

    @Test
    void testGetShowById() {

        Long id = repository.findAll().get(0).getId();

        ShowResponse show = showService.getShowById(id);

        assertNotNull(show);
        assertEquals(id, show.getId());

        System.out.println("Show ID: " + show.getId());
    }

    @Test
    void testInvalidShowId() {

        assertThrows(
            RuntimeException.class,
            () -> showService.getShowById(-1L)
        );

        System.out.println("Invalid Show ID Test Passed");
    }

    @Test
    void testShowDetails() {

        List<ShowResponse> shows =
                showService.getAllShows();

        assertFalse(shows.isEmpty());

        ShowResponse show = shows.get(0);

        assertNotNull(show);
        assertNotNull(show.getId());

        System.out.println("Show Details: " + show);
    }

    @Test
    void testShowCount() {

        long databaseCount = repository.count();

        int serviceCount =
                showService.getAllShows().size();

        assertEquals(databaseCount, serviceCount);

        System.out.println("Database Count: " + databaseCount);
        System.out.println("Service Count: " + serviceCount);
    }

    @Test
    void testDeleteInvalidShow() {

        assertThrows(
            RuntimeException.class,
            () -> showService.deleteShow(-1L)
        );

        System.out.println("Invalid Show Deletion Test Passed");
    }
}