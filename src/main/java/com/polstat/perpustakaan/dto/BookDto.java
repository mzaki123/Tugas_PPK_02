package com.polstat.perpustakaan.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // kumpulan dari panggilan lombok ( setter , getter )
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class BookDto {
    private Long id;

    @NotEmpty(message = "Judul Buku Wajib Diisi")
    private String title;

    @NotNull(message = "Penulis Buku Wajib Diisi")
    private String author;

    private String description;
}
