package ir.amirreza.data.models.cart

import ir.amirroid.ktoradmin.annotations.exposed.ExposedTable
import ir.amirroid.ktoradmin.annotations.info.ColumnInfo
import ir.amirroid.ktoradmin.annotations.info.IgnoreColumn
import ir.amirroid.ktoradmin.annotations.references.ManyToOneReferences
import ir.amirreza.data.models.products.Product
import org.jetbrains.exposed.sql.Table

@ExposedTable(
    "cartitem",
    "id",
    singularName = "Cart Item",
    pluralName = "Cart Items",
    groupName = "Cart",
    iconFile = "/static/images/box.png"
)
object CartItem : Table() {
    @IgnoreColumn
    val id = integer("id").autoIncrement()

    @ColumnInfo("cart_id", verboseName = "Cart")
    @ManyToOneReferences("cart", "id")
    val cartId = integer("cart_id").references(Cart.id)

    @ColumnInfo("product_id", verboseName = "Product")
    @ManyToOneReferences("product", "id")
    val productId = integer("product_id").references(Product.id)

    @ColumnInfo(defaultValue = "1")
    val quantity = integer("quantity").default(1)

    override val primaryKey = PrimaryKey(id)
}
