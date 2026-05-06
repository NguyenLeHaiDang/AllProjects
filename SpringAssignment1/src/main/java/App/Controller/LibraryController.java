package App.Controller;

import App.Service.BookService;
import App.Service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {
private final BookService bookService;
private final MemberService memberService;
@Autowired
public LibraryController(BookService bookService, MemberService memberService) {
this.bookService = bookService;
this.memberService = memberService;
}
@GetMapping("/")
public String home() {
    return "Library API is running";
}
@GetMapping("/book")
public String book() {
return bookService.getBookInfo();
}
@GetMapping("/member")
public String member() {
return memberService.getMemberInfo();

}
}
