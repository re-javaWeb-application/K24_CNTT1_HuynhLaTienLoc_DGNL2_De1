package com.re.k24_cntt1_huynhlatienloc_de01.model;

import com.re.k24_cntt1_huynhlatienloc_de01.validation.ValidPublicationYear;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class Book {
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống.")
    @Size(min = 5, max = 200, message = "Tiêu đề phải từ 5 đến 200 ký tự.")
    private String title;

    @NotBlank(message = "Tác giả không được để trống.")
    @Size(min = 3, max = 100, message = "Tác giả phải từ 3 đến 100 ký tự.")
    private String author;

    @NotBlank(message = "Thể loại không được để trống.")
    @Pattern(regexp = "Khoa học|Tiểu thuyết|Lịch sử|Thiếu nhi", message = "Thể loại không hợp lệ.")
    private String genre;

    @NotNull(message = "Năm xuất bản không được để trống.")
    @Min(value = 1900, message = "Năm xuất bản phải từ 1900 trở lên.")
    @ValidPublicationYear
    private Integer year;

    @NotNull(message = "Số trang không được để trống.")
    @Min(value = 20, message = "Số trang phải từ 20 trở lên.")
    @Max(value = 2000, message = "Số trang không được vượt quá 2000.")
    private Integer pages;

    @Size(max = 100, message = "Nhà xuất bản tối đa 100 ký tự.")
    private String publisher;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
