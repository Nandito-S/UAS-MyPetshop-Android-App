<?php
require 'koneksi.php';

$sql = "SELECT g.id_grooming, g.id_pelanggan, g.id_user, p.nama_pelanggan,
               g.jenis_hewan, g.jumlah_hewan, g.jenis_layanan, g.status_antrian, g.tanggal_pesan
        FROM transaksi_grooming g
        JOIN pelanggan p ON p.id_pelanggan = g.id_pelanggan
        ORDER BY g.tanggal_pesan DESC";

$hasil = mysqli_query($koneksi, $sql);
if (!$hasil) {
    kirimRespon(false, 'Query gagal: ' . mysqli_error($koneksi));
}

$data = [];
while ($row = mysqli_fetch_assoc($hasil)) {
    $data[] = $row;
}

kirimRespon(true, 'Data grooming berhasil diambil', $data);
