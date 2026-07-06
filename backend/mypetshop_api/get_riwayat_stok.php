<?php
require 'koneksi.php';


$idBarang = (int) ($_GET['id_barang'] ?? 0);

$sql = "SELECT r.id_mutasi, r.id_barang, b.nama_barang, r.jenis_mutasi, r.kategori_keluar,
               r.jumlah, r.total_harga, r.tanggal_mutasi
        FROM riwayat_stok r
        JOIN barang b ON b.id_barang = r.id_barang";
if ($idBarang > 0) {
    $sql .= " WHERE r.id_barang = $idBarang";
}
$sql .= " ORDER BY r.tanggal_mutasi DESC";

$hasil = mysqli_query($koneksi, $sql);
if (!$hasil) {
    kirimRespon(false, 'Query gagal: ' . mysqli_error($koneksi));
}

$data = [];
while ($row = mysqli_fetch_assoc($hasil)) {
    $data[] = $row;
}

kirimRespon(true, 'Riwayat stok berhasil diambil', $data);
