<?php
require 'koneksi.php';


$cari = mysqli_real_escape_string($koneksi, $_GET['cari'] ?? '');

$sql = "SELECT id_barang, nama_barang, stok_tersedia, harga_satuan FROM barang";
if ($cari !== '') {
    $sql .= " WHERE nama_barang LIKE '%$cari%'";
}
$sql .= " ORDER BY nama_barang ASC";

$hasil = mysqli_query($koneksi, $sql);

if (!$hasil) {
    kirimRespon(false, 'Query gagal: ' . mysqli_error($koneksi));
}

$data = [];
while ($row = mysqli_fetch_assoc($hasil)) {
    $data[] = $row;
}

kirimRespon(true, 'Data barang berhasil diambil', $data);
