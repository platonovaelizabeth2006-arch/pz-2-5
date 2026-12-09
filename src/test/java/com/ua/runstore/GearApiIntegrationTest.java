package com.ua.runstore;

import com.jayway.jsonpath.JsonPath;
import com.ua.runstore.repository.GearRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class GearApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private GearRepository repository;

    @BeforeEach
    void clearState() {
        repository.deleteAll();
    }

    private long givenGear(String title, String category, String price) throws Exception {
        String body = """
                {
                  "title": "%s",
                  "brand": "TestBrand",
                  "category": "%s",
                  "price": %s,
                  "description": "Опис",
                  "previewImageUrl": "/images/test.jpg",
                  "galleryUrls": ["/images/test.jpg"],
                  "specifications": [{"title": "Вага", "value": "200 г"}]
                }
                """.formatted(title, category, price);

        MvcResult result = mockMvc.perform(post("/api/gear")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andReturn();

        Number id = JsonPath.read(result.getResponse().getContentAsString(), "$.id");
        return id.longValue();
    }

    @Test
    void paginationAndSorting_returnsRequestedSliceInOrder() throws Exception {
        givenGear("Товар A", "Кат1", "1000.00");
        givenGear("Товар B", "Кат1", "3000.00");
        givenGear("Товар C", "Кат1", "2000.00");

        mockMvc.perform(get("/api/gear/page")
                        .param("page", "0")
                        .param("size", "2")
                        .param("sort", "price,desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2))
                .andExpect(jsonPath("$.content[0].title").value("Товар B"))
                .andExpect(jsonPath("$.content[1].title").value("Товар C"))
                .andExpect(jsonPath("$.totalElements").value(3))
                .andExpect(jsonPath("$.totalPages").value(2));
    }

    @Test
    void discountedViewAndCategoryCountFunction_workOnRealPostgres() throws Exception {
        givenGear("Дешевий товар", "Аксесуари", "950.00");
        givenGear("Дорогий товар", "Аксесуари", "5500.00");

        mockMvc.perform(get("/api/gear/discounted"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Дешевий товар"));

        mockMvc.perform(get("/api/gear/count").param("category", "Аксесуари"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(2));
    }
}
