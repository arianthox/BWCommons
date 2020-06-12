package com.globant.brainwaves.commons.api;

import com.globant.brainwaves.commons.dto.PatternFileInfoDTO;
import com.globant.brainwaves.commons.dto.ResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "CoreEngine")
public interface PatternController {
    @GetMapping("/pattern/name/{name}")
    ResponseEntity<ResponseDTO<PatternFileInfoDTO>> findByName(@PathVariable("name") String name);

    @PostMapping("/pattern")
    ResponseEntity<ResponseDTO<String>> savePattern(@RequestBody PatternFileInfoDTO pattern);

    @GetMapping("/pattern/type/{type}")
    ResponseEntity<ResponseDTO<List<PatternFileInfoDTO>>> findByType(@PathVariable("type") String type);

    @DeleteMapping(value = "/pattern/delete/{id}")
    ResponseEntity<String> deleteById(@PathVariable("id") String id);

    }
