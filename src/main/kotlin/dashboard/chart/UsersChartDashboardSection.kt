package ir.amirreza.dashboard.chart

import ir.amirroid.ktoradmin.dashboard.chart.ChartDashboardSection
import ir.amirreza.data.models.profile.UserRole
import ir.amirroid.ktoradmin.models.chart.AdminChartStyle
import ir.amirroid.ktoradmin.models.chart.ChartDashboardAggregationFunction
import ir.amirroid.ktoradmin.models.chart.ChartField

class UsersChartDashboardSection : ChartDashboardSection() {
    override val aggregationFunction: ChartDashboardAggregationFunction
        get() = ChartDashboardAggregationFunction.COUNT
    override val tableName: String
        get() = "users"
    override val labelField: String
        get() = "role"
    override val valuesFields: List<ChartField>
        get() = listOf(
            ChartField(
                "id"
            )
        )
    override val chartStyle: AdminChartStyle
        get() = AdminChartStyle.PIE

    override fun provideBorderColor(label: String, valueField: String): String? {
        return null
    }

    override fun provideFillColor(label: String, valueField: String): String? {
        return when (label) {
            UserRole.CUSTOMER.name -> "blue"
            UserRole.BUYER.name -> "red"
            else -> "green"
        }
    }

    override val borderWidth: Float
        get() = 2f

    override val sectionName: String
        get() = "User roles"
    override val index: Int
        get() = 7
}