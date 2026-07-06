<?php

function cariAtauBuatPelanggan($koneksi, $nama) {
    $namaEsc = mysqli_real_escape_string($koneksi, trim($nama));

    $cek = mysqli_query($koneksi, "SELECT id_pelanggan FROM pelanggan WHERE nama_pelanggan = '$namaEsc' LIMIT 1");
    if ($cek && mysqli_num_rows($cek) > 0) {
        return (int) mysqli_fetch_assoc($cek)['id_pelanggan'];
    }

    mysqli_query($koneksi, "INSERT INTO pelanggan (nama_pelanggan, no_telepon) VALUES ('$namaEsc', NULL)");
    return mysqli_insert_id($koneksi);
}
