package org.example.miniproject_ss06.controller;

import org.example.miniproject_ss06.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("books")
public class BookController {
    List<Book> books = Arrays.asList(
            new Book(1, "Những cơn gió nhẹ", "Nguyễn Trung Trực", 24000),
            new Book(2, "Tôi thấy hoa vàng trên cỏ xanh", "Nguyễn Nhật Ánh", 98000),
            new Book(3, "Hôm nay tôi buồn", "Phùng Khánh Linh", 50000),
            new Book(4, "Không gia đình", "Hector Malot", 80000)
    );

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        return "book";
    }
}
