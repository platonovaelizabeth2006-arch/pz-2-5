package com.ua.runstore.web;

import com.ua.runstore.service.GearService;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.PageDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GearController.class)
class GearControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GearService gearService;

    @Test
    void page_returnsPageDtoWithMetadata() throws Exception {
        PageDto<GearCardDto> pageDto = new PageDto<>(
                List.of(new GearCardDto(1L, "Garmin Forerunner 55", "Garmin", new BigDecimal("8499.00"), "/img.jpg")),
                0,
                5,
                16,
                4
        );
        when(gearService.searchPage(isNull(), isNull(), isNull(), isNull(), any()))
                .thenReturn(pageDto);

        mockMvc.perform(get("/api/gear/page")
                        .param("page", "0")
                        .param("size", "5")
                        .param("sort", "price,desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.size").value(5))
                .andExpect(jsonPath("$.totalElements").value(16))
                .andExpect(jsonPath("$.totalPages").value(4));
    }
}
