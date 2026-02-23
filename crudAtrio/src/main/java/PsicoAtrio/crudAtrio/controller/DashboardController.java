package PsicoAtrio.crudAtrio.controller;

import PsicoAtrio.crudAtrio.entity.DashboardPacienteDTO;
import PsicoAtrio.crudAtrio.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public DashboardPacienteDTO dashboard() {
        return dashboardService.montarDashboard();
    }
}