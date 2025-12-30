package com.example.ex6

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(color = MaterialTheme.colorScheme.background) {
                LibraryApp()
            }
        }
    }
}

@Composable
fun LibraryApp() {
    var books by remember { mutableStateOf(listOf(
        Book(1, "Sách Giải Thuật"),
        Book(2, "Lập trình Kotlin"),
        Book(3, "Jetpack Compose Cơ Bản")
    )) }
    
    var staffs by remember { mutableStateOf(listOf(
        Staff(1, "Nguyễn Văn A"),
        Staff(2, "Trần Thị B")
    )) }

    var selectedTabIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = selectedTabIndex == 0,
                    onClick = { selectedTabIndex = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Quản lý") }
                )
                NavigationBarItem(
                    selected = selectedTabIndex == 1,
                    onClick = { selectedTabIndex = 1 },
                    icon = { Icon(Icons.Default.List, contentDescription = null) },
                    label = { Text("DS Sách") }
                )
                NavigationBarItem(
                    selected = selectedTabIndex == 2,
                    onClick = { selectedTabIndex = 2 },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Nhân viên") }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedTabIndex) {
                0 -> ManageBorrowScreen(books, staffs) { updatedBooks, updatedStaffs ->
                    books = updatedBooks
                    staffs = updatedStaffs
                }
                1 -> BookListScreen(books)
                2 -> StaffListScreen(staffs)
            }
        }
    }
}

@Composable
fun ManageBorrowScreen(
    books: List<Book>,
    staffs: List<Staff>,
    onUpdate: (List<Book>, List<Staff>) -> Unit
) {
    val context = LocalContext.current
    var selectedStaff by remember { mutableStateOf(staffs[0]) }
    var expanded by remember { mutableStateOf(false) }
    val selectedIds = remember { mutableStateListOf<Int>() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "Hệ thống Quản lý Thư viện", 
            style = MaterialTheme.typography.headlineSmall, 
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Text("Nhân viên đang thao tác", style = MaterialTheme.typography.titleSmall)
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(
                value = selectedStaff.name,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier.weight(1f)
            )
            Box(modifier = Modifier.padding(start = 8.dp)) {
                Button(onClick = { expanded = true }) {
                    Text("Đổi")
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    staffs.forEach { staff ->
                        DropdownMenuItem(
                            text = { Text(staff.name) }, 
                            onClick = {
                                selectedStaff = staff
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text("Danh sách sách có sẵn", style = MaterialTheme.typography.titleSmall)
        
        Card(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp) 
        ) {
            val availableBooks = books.filter { !it.isBorrowed }
            if (availableBooks.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Hết sách có sẵn")
                }
            } else {
                LazyColumn {
                    items(availableBooks) { book ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(8.dp).fillMaxWidth()
                        ) {
                            Checkbox(
                                checked = selectedIds.contains(book.id),
                                onCheckedChange = { 
                                    if (it) selectedIds.add(book.id) else selectedIds.remove(book.id) 
                                }
                            )
                            Text(book.title)
                        }
                    }
                }
            }
        }

        Button(
            onClick = {
                if (selectedIds.isEmpty()) {
                    Toast.makeText(context, "Vui lòng chọn sách!", Toast.LENGTH_SHORT).show()
                } else {
                    val updatedBooks = books.map { 
                        if (selectedIds.contains(it.id)) it.copy(isBorrowed = true) else it 
                    }
                    val chosenBooks = books.filter { selectedIds.contains(it.id) }
                    val updatedStaffs = staffs.map { staff ->
                        if (staff.id == selectedStaff.id) {
                            staff.copy(borrowedBooks = (staff.borrowedBooks + chosenBooks).toMutableList())
                        } else staff
                    }
                    onUpdate(updatedBooks, updatedStaffs)
                    selectedIds.clear()
                    Toast.makeText(context, "Mượn sách thành công!", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)) 
        ) {
            Text("Thêm")
        }
    }
}

@Composable
fun BookListScreen(books: List<Book>) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Tất cả sách trong kho", style = MaterialTheme.typography.headlineSmall)
        LazyColumn {
            items(books) { book ->
                val status = if (book.isBorrowed) "Đã mượn" else "Sẵn có"
                val color = if (book.isBorrowed) Color.Red else Color(0xFF4CAF50)
                
                ListItem( 
                    headlineContent = { Text(book.title) },
                    supportingContent = { Text(status, color = color) }
                )
                HorizontalDivider() 
            }
        }
    }
}

@Composable
fun StaffListScreen(staffs: List<Staff>) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Danh sách nhân viên", style = MaterialTheme.typography.headlineSmall)
        LazyColumn {
            items(staffs) { staff ->
                ListItem(
                    headlineContent = { Text(staff.name) },
                    supportingContent = { 
                        val titles = staff.borrowedBooks.joinToString { it.title }
                        Text(if (titles.isEmpty()) "Chưa mượn" else "Đang mượn: $titles")
                    },
                    leadingContent = { Icon(Icons.Default.Person, contentDescription = null) }
                )
                HorizontalDivider()
            }
        }
    }
}
