package com.order.processing.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.order.processing.dto.DashboardResponse;

import com.order.processing.service.DashboardService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;


    @GetMapping
    public DashboardResponse dashboard() {

        return dashboardService.getDashboard();

    }

}