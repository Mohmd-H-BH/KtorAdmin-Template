package ir.amirreza.data.models.products

import ir.amirroid.ktoradmin.annotations.display.DisplayFormat
import ir.amirroid.ktoradmin.annotations.exposed.ExposedTable
import ir.amirroid.ktoradmin.annotations.info.ColumnInfo
import ir.amirroid.ktoradmin.annotations.info.IgnoreColumn
import ir.amirroid.ktoradmin.annotations.query.AdminQueries
import ir.amirroid.ktoradmin.annotations.references.ManyToOneReferences
import ir.amirroid.ktoradmin.annotations.text_area.TextAreaField
import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.Table

@ExposedTable(
    tableName = "category",
    primaryKey = "id",
    singularName = "Category",
    pluralName = "Categories",
    groupName = "Products",
    iconFile = "/static/images/category.png"
)
@AdminQueries(
    searches = ["name", "description"],
    filters = ["parent_category_id"]
)
@DisplayFormat(
    format = "Category: {parent_category_id.name} -> {id}: {name}"
)
object Category : Table() {
    @IgnoreColumn
    val id = integer("id").autoIncrement()
    val name = varchar("name", 100).uniqueIndex()

    @TextAreaField
    val description = text("description").nullable()

    @ManyToOneReferences("category", "id")
    @ColumnInfo("parent_category_id", nullable = true)
    val parentCategoryId = integer("parent_category_id").references(id, onDelete = ReferenceOption.SET_NULL).nullable()

    override val primaryKey = PrimaryKey(id)
}