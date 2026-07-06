<?php
require 'koneksi.php';


if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$idPethotel = (int) ($_POST['id_pethotel'] ?? 0);
if ($idPethotel <= 0) {
    kirimRespon(false, 'id_pethotel tidak valid');
}

$sql = "DELETE FROM transaksi_pethotel WHERE id_pethotel = $idPethotel";
if (mysqli_query($koneksi, $sql)) {
    kirimRespon(true, 'Booking pet hotel berhasil dihapus');
} else {
    kirimRespon(false, 'Gagal menghapus: ' . mysqli_error($koneksi));
}
