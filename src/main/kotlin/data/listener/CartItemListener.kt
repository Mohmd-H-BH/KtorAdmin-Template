package ir.amirreza.data.listener

import ir.amirroid.ktoradmin.listener.AdminEventListener
import ir.amirroid.ktoradmin.models.events.ColumnEvent
import ir.amirroid.ktoradmin.models.events.FileEvent

class AdminListener() : AdminEventListener() {
    override suspend fun onInsertJdbcData(
        tableName: String,
        objectPrimaryKey: String,
        events: List<ColumnEvent>
    ) {
        if (tableName == "tasks") {
            events.find { it.columnSet.columnName == "file" }?.let {
                if (it.changed.not()) return
                (it.value as? FileEvent)?.also {
                    println("Processing file: ${it.fileName}")
                    // Handle Save Thumbnail
                }
            }
        }
    }
}