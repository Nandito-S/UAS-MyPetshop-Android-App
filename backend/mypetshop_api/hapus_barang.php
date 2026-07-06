<?php
require 'koneksi.php';


if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$idBarang = (int) ($_POST['id_barang'] ?? 0);
if ($idBarang <= 0) {
    kirimRespon(false, 'id_barang tidak valid');
}


$sql = "DELETE FROM barang WHERE id_barang = $idBarang";
if (mysqli_query($koneksi, $sql)) {
    kirimRespon(true, 'Barang berhasil dihapus');
} else {
    kirimRespon(false, 'Gagal menghapus barang: ' . mysqli_error($koneksi));
}
