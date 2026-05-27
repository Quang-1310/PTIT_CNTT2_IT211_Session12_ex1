package ra.edu.ptit_cntt2_it211_session12_ex1.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session12_ex1.model.dto.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session12_ex1.model.entity.Book;
import ra.edu.ptit_cntt2_it211_session12_ex1.service.BookService;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<?>> getAllBooks() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sách thành công!",
                bookService.getAllBooks(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<?>> getBookById(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy sách theo id thành công!",
                bookService.getBookById(id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<?>> createBook(@RequestBody Book book) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm sách thành công!",
                bookService.createBook(book),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<?>> updateBook(
            @PathVariable Long id,
            @RequestBody Book book
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Cập nhật sách thành công!",
                bookService.updateBook(id, book),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
