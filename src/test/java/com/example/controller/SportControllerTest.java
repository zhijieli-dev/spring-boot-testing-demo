package com.example.controller;

import com.example.config.SecurityConfig;
import com.example.dto.request.SportRequest;
import com.example.dto.response.SportResponse;
import com.example.entity.Sport;
import com.example.exception.sport.SportException;
import com.example.exception.sport.SportExceptionEnum;
import com.example.mapper.SportMapper;
import com.example.service.SportService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = SportController.class)
@Import({SecurityConfig.class, SportMapper.class})
public class SportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SportService sportService;

    @Test
    void shouldReturnSportWhenIdExists() throws Exception {
        Sport sport = new Sport();
        sport.setId(1L);
        sport.setName("XXX");

        when(sportService.getSportById(1L)).thenReturn(sport);

        mockMvc.perform(get("/api/sports/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("XXX"));
    }

    @Test
    void shouldReturnNotFoundWhenSportDoesNotExist() throws Exception {
        when(sportService.getSportById(1L)).thenThrow(new SportException(SportExceptionEnum.SPORT_NOT_FOUND));

        mockMvc.perform(get("/api/sports/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(1000));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldReturnBadRequestWhenNameIsBlank() throws Exception {
        mockMvc.perform(post("/api/sports")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                   {
                                        "name": ""
                                   }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(400))
                .andExpect(jsonPath("$.message").value("name can't be blank"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void shouldReturnForbiddenWhenUserCreatesSport() throws Exception {
        mockMvc.perform(post("/api/sports")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "XXX"
                                }
                                """))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldReturnUnauthorizedWhenUserIsNotAuthenticated() throws Exception {
        mockMvc.perform(post("/api/sports")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "XXX"
                                }
                                """))
                .andExpect(status().isUnauthorized());
    }
}
