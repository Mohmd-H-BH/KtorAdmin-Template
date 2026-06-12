package ir.amirreza.data.models.cart

import ir.amirroid.ktoradmin.annotations.display.DisplayFormat
import ir.amirroid.ktoradmin.annotations.exposed.ExposedTable
import ir.amirroid.ktoradmin.annotations.info.ColumnInfo
import ir.amirroid.ktoradmin.annotations.info.IgnoreColumn
import ir.amirroid.ktoradmin.annotations.query.AdminQueries
import ir.amirroid.ktoradmin.annotations.references.ManyToOneReferences
import ir.amirroid.ktoradmin.annotations.references.OneToOneReferences
import ir.amirreza.data.models.profile.Users
import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.Table

@ExposedTable(
    "cart", "id", groupName = "Cart",
    iconFile = "/static/images/bag.png"
)
@AdminQueries(
    searches = ["user_id.full_name"]
)
@DisplayFormat(
    format = "User: {user_id.full_name}",
)
object Cart : Table() {
    @IgnoreColumn
    val id = integer("id").autoIncrement()

    @ColumnInfo("user_id", verboseName = "User")
    @OneToOneReferences("users", "id")
    val userId = integer("user_id").references(Users.id, onDelete = ReferenceOption.CASCADE)

    override val primaryKey = PrimaryKey(id)
}