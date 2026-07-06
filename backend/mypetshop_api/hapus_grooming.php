<?php
require 'koneksi.php';


if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$idGrooming = (int) ($_POST['id_grooming'] ?? 0);
if ($idGrooming <= 0) {
    kirimRespon(false, 'id_grooming tidak valid');
}

$sql = "DELETE FROM transaksi_grooming WHERE id_grooming = $idGrooming";
if (mysqli_query($koneksi, $sql)) {
    kirimRespon(true, 'Antrean grooming berhasil dihapus');
} else {
    kirimRespon(false, 'Gagal menghapus: ' . mysqli_error($koneksi));
}
