package bsdex.management.navigator.data.repository

import bsdex.management.navigator.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Growth Strategy Sprint",
            category = "Strategy Development",
            description = "A focused executive sprint that clarifies market position, growth priorities, investment themes, and the decisions needed for a 12-month strategic roadmap.",
            price = 420.0,
            durationMinutes = 90,
            features = listOf("Leadership interview brief", "Strategic option map", "Prioritized 12-month roadmap", "Board-ready summary"),
            availableTime = listOf(java.time.LocalTime.of(9, 30), java.time.LocalTime.of(13, 0), java.time.LocalTime.of(16, 0)),
            imageUrl = "https://images.unsplash.com/photo-1620325867502-221cfb5faa5f?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 2,
            name = "Organizational Design Review",
            category = "Organizational Design",
            description = "An operating model review that evaluates roles, spans of control, decision rights, and accountability gaps across leadership and delivery teams.",
            price = 360.0,
            durationMinutes = 75,
            features = listOf("Current-state structure scan", "Decision-rights assessment", "Role clarity recommendations", "Implementation sequence"),
            availableTime = listOf(java.time.LocalTime.of(10, 0), java.time.LocalTime.of(14, 30), java.time.LocalTime.of(17, 0)),
            imageUrl = "https://images.unsplash.com/photo-1587440871875-191322ee64b0?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 3,
            name = "KPI System Implementation",
            category = "Performance Management",
            description = "Design a practical KPI architecture linking strategic goals, team scorecards, management cadence, and executive reporting.",
            price = 390.0,
            durationMinutes = 90,
            features = listOf("Metric tree design", "Scorecard templates", "Review cadence model", "Adoption risk checklist"),
            availableTime = listOf(java.time.LocalTime.of(9, 0), java.time.LocalTime.of(12, 30), java.time.LocalTime.of(15, 30)),
            imageUrl = "https://images.unsplash.com/photo-1526628953301-3e589a6a8b74?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 4,
            name = "Process Optimization Audit",
            category = "Operational Excellence",
            description = "A structured review of core workflows to find bottlenecks, duplicated effort, handoff friction, and automation opportunities.",
            price = 310.0,
            durationMinutes = 60,
            features = listOf("Workflow diagnostic", "Waste and delay map", "Automation opportunity list", "Quick-win backlog"),
            availableTime = listOf(java.time.LocalTime.of(11, 0), java.time.LocalTime.of(15, 0), java.time.LocalTime.of(18, 0)),
            imageUrl = "https://images.unsplash.com/photo-1531403009284-440f080d1e12?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 5,
            name = "Management System Audit",
            category = "Management Audit",
            description = "Assess planning, governance, reporting, meeting cadence, escalation paths, and management controls against growth-stage needs.",
            price = 450.0,
            durationMinutes = 120,
            features = listOf("Governance maturity review", "Reporting flow assessment", "Control gap register", "Executive action plan"),
            availableTime = listOf(java.time.LocalTime.of(8, 30), java.time.LocalTime.of(13, 30), java.time.LocalTime.of(16, 30)),
            imageUrl = "https://images.unsplash.com/photo-1620221905485-86b2e9e1b594?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 6,
            name = "Executive Reporting Blueprint",
            category = "Performance Management",
            description = "Create a concise reporting model for leadership teams: decision-oriented dashboards, owners, definitions, and review rituals.",
            price = 280.0,
            durationMinutes = 60,
            features = listOf("Dashboard structure", "Metric dictionary", "Owner model", "Meeting agenda pack"),
            availableTime = listOf(java.time.LocalTime.of(10, 30), java.time.LocalTime.of(14, 0), java.time.LocalTime.of(17, 30)),
            imageUrl = "https://images.unsplash.com/photo-1600132806370-bf17e65e942f?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 7,
            name = "Change Management Plan",
            category = "Change Management",
            description = "Prepare leaders for transformation with stakeholder mapping, communications, resistance planning, and adoption checkpoints.",
            price = 340.0,
            durationMinutes = 75,
            features = listOf("Stakeholder heatmap", "Communication plan", "Adoption milestones", "Resistance response playbook"),
            availableTime = listOf(java.time.LocalTime.of(9, 30), java.time.LocalTime.of(12, 0), java.time.LocalTime.of(15, 0)),
            imageUrl = "https://images.unsplash.com/photo-1654931799020-ce7cf3f4a2c7?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 8,
            name = "Strategic Session Facilitation",
            category = "Strategy Development",
            description = "A facilitated leadership session that converts divergent views into decisions, priorities, owners, and measurable next steps.",
            price = 520.0,
            durationMinutes = 150,
            features = listOf("Session design", "Decision facilitation", "Priority scoring", "Owner and milestone register"),
            availableTime = listOf(java.time.LocalTime.of(10, 0), java.time.LocalTime.of(13, 0), java.time.LocalTime.of(16, 0)),
            imageUrl = "https://images.unsplash.com/photo-1557804506-669a67965ba0?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 9,
            name = "Restructuring Readiness Review",
            category = "Organizational Design",
            description = "Evaluate whether a restructuring initiative is ready to launch, including leadership alignment, communication risks, and transition controls.",
            price = 410.0,
            durationMinutes = 90,
            features = listOf("Readiness score", "Transition risk register", "People impact map", "Launch checklist"),
            availableTime = listOf(java.time.LocalTime.of(8, 0), java.time.LocalTime.of(12, 30), java.time.LocalTime.of(16, 30)),
            imageUrl = "https://images.unsplash.com/photo-1769794370969-eee773593604?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 10,
            name = "Operational Improvement Portfolio",
            category = "Operational Excellence",
            description = "Build a ranked portfolio of operational improvements with effort sizing, benefit cases, owners, and governance for execution.",
            price = 370.0,
            durationMinutes = 90,
            features = listOf("Improvement inventory", "Benefit and effort scoring", "Governance rhythm", "90-day execution portfolio"),
            availableTime = listOf(java.time.LocalTime.of(9, 0), java.time.LocalTime.of(13, 30), java.time.LocalTime.of(15, 30)),
            imageUrl = "https://images.unsplash.com/photo-1686061592689-312bbfb5c055?auto=format&fit=crop&w=1200&q=80",
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}
