package ir.amirreza.data.models.profile

import ir.amirroid.ktoradmin.annotations.display.DisplayFormat
import ir.amirroid.ktoradmin.annotations.exposed.ExposedTable
import ir.amirroid.ktoradmin.annotations.info.ColumnInfo
import ir.amirroid.ktoradmin.annotations.limit.Limits
import ir.amirroid.ktoradmin.annotations.query.AdminQueries
import ir.amirroid.ktoradmin.annotations.references.OneToOneReferences
import org.jetbrains.exposed.sql.ReferenceOption
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.kotlin.datetime.datetime

@ExposedTable(
    tableName = "token",
    primaryKey = "user_id",
    singularName = "token",
    pluralName = "tokens",
    groupName = "Profiles"
)
@AdminQueries(
    searches = ["user_id.full_name"],
    filters = ["expired_at"]
)
object TokenTable : Table() {
    @ColumnInfo("user_id", verboseName = "User")
    @OneToOneReferences("users", "id")
    val userId = integer("user_id").references(Users.id, onDelete = ReferenceOption.CASCADE)

    val token = text("token")

    @ColumnInfo("expired_at")
    @Limits(
        minDateRelativeToNow = 0
    )
    val expiredAt = datetime("expired_at")
    override val primaryKey = PrimaryKey(userId)
}