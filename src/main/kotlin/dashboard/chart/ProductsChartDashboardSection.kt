package ir.amirreza.dashboard.chart

import ir.amirroid.ktoradmin.dashboard.chart.ChartDashboardSection
import ir.amirroid.ktoradmin.models.chart.AdminChartStyle
import ir.amirroid.ktoradmin.models.chart.ChartDashboardAggregationFunction
import ir.amirroid.ktoradmin.models.chart.ChartField

class ProductsChartDashboardSection : ChartDashboardSection() {
    override val aggregationFunction: ChartDashboardAggregationFunction
        get() = ChartDashboardAggregationFunction.ALL
    override val tableName: String
        get() = "product"
    override val labelField: String
        get() = "name"
    override val valuesFields: List<ChartField>
        get() = listOf(
            ChartField(
                "price"
            )
        )
    override val chartStyle: AdminChartStyle
        get() = AdminChartStyle.LINE

    override val limitCount: Int?
        get() = 10

    override fun provideBorderColor(label: String, valueField: String): String? {
        return "black"
    }

    override fun provideFillColor(label: String, valueField: String): String? {
        return "wheat"
    }


    override val tension: Float
        get() = .4f

    override val sectionName: String
        get() = "Products prices"
    override val index: Int
        get() = 5
}