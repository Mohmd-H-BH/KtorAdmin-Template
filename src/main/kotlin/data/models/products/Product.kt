package ir.amirreza.data.models.products

import ir.amirroid.ktoradmin.annotations.date.AutoNowDate
import ir.amirroid.ktoradmin.annotations.display.DisplayFormat
import ir.amirroid.ktoradmin.annotations.display.PanelDisplayList
import ir.amirroid.ktoradmin.annotations.exposed.ExposedTable
import ir.amirroid.ktoradmin.annotations.info.ColumnInfo
import ir.amirroid.ktoradmin.annotations.info.IgnoreColumn
import ir.amirroid.ktoradmin.annotations.limit.Limits
import ir.amirroid.ktoradmin.annotations.preview.Preview
import ir.amirroid.ktoradmin.annotations.query.AdminQueries
import ir.amirroid.ktoradmin.annotations.references.ManyToOneReferences
import ir.amirroid.ktoradmin.annotations.rich_editor.RichEditor
import ir.amirroid.ktoradmin.annotations.uploads.LocalUpload
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.kotlin.datetime.CurrentDateTime
import org.jetbrains.exposed.sql.kotlin.datetime.datetime

@ExposedTable(
    "product",
    "id",
    groupName = "Products",
    iconFile = "/static/images/products.png"
)
@PanelDisplayList(
    "name",
    "price",
    "stock_quantity",
)
@AdminQueries(
    searches = ["name"],
    filters = ["category_id"]
)
@DisplayFormat(
    format = "{name}: {price}$"
)
object Product : Table() {
    @IgnoreColumn
    val id = integer("id").autoIncrement()

    @Limits(
        maxLength = 255
    )
    val name = varchar("name", 255)

    @RichEditor
    val description = text("description")

    val price = long("price")

    @ColumnInfo("stock_quantity", defaultValue = "0")
    val stockQuantity = integer("stock_quantity").default(0)

    @ColumnInfo("image_url", nullable = true, verboseName = "Image")
    @LocalUpload
    @Preview("image")
    val imageUrl = varchar("image_url", 255).nullable()

    @ColumnInfo(
        "category_id",
        verboseName = "Category"
    )
    @ManyToOneReferences("category", "id")
    val categoryId = integer("category_id").references(Category.id)

    @ColumnInfo("created_at", verboseName = "Created at")
    @AutoNowDate
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)

    @ColumnInfo("updated_at")
    @AutoNowDate(updateOnChange = true)
    val updatedAt = datetime("updated_at").defaultExpression(CurrentDateTime)

    override val primaryKey = PrimaryKey(id)
}