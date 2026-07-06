<?php
require 'koneksi.php';
require 'pelanggan_helper.php';


if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$idPethotel    = (int) ($_POST['id_pethotel'] ?? 0);
$namaPelanggan = trim($_POST['nama_pelanggan'] ?? '');
$idUser        = (int) ($_POST['id_user'] ?? 0);
$jenisHewan    = mysqli_real_escape_string($koneksi, $_POST['jenis_hewan'] ?? '');
$jumlahHewan   = (int) ($_POST['jumlah_hewan'] ?? 1);
$kandang       = mysqli_real_escape_string($koneksi, $_POST['nomor_kandang'] ?? '');
$kamar         = mysqli_real_escape_string($koneksi, $_POST['jenis_kamar'] ?? '');
$checkIn       = mysqli_real_escape_string($koneksi, $_POST['tgl_check_in'] ?? '');
$checkOut      = mysqli_real_escape_string($koneksi, $_POST['tgl_check_out'] ?? '');
$totalHarga    = (int) ($_POST['total_harga'] ?? 0);

if ($namaPelanggan === '' || $idUser <= 0 || $jenisHewan === '' || $kandang === '' ||
    $kamar === '' || $checkIn === '' || $checkOut === '') {
    kirimRespon(false, 'Data tidak lengkap atau tidak valid');
}

$idPelanggan = cariAtauBuatPelanggan($koneksi, $namaPelanggan);

if ($idPethotel > 0) {
  
    $sql = "UPDATE transaksi_pethotel SET
                id_pelanggan = $idPelanggan,
                jenis_hewan = '$jenisHewan',
                jumlah_hewan = $jumlahHewan,
                nomor_kandang = '$kandang',
                jenis_kamar = '$kamar',
                tgl_check_in = '$checkIn',
                tgl_check_out = '$checkOut',
                total_harga = $totalHarga
            WHERE id_pethotel = $idPethotel";

    if (mysqli_query($koneksi, $sql)) {
        kirimRespon(true, 'Booking pet hotel berhasil diperbarui');
    } else {
        kirimRespon(false, 'Gagal memperbarui: ' . mysqli_error($koneksi));
    }
} else {

    $sql = "INSERT INTO transaksi_pethotel
                (id_pelanggan, id_user, jenis_hewan, jumlah_hewan, nomor_kandang, jenis_kamar, tgl_check_in, tgl_check_out, total_harga)
            VALUES
                ($idPelanggan, $idUser, '$jenisHewan', $jumlahHewan, '$kandang', '$kamar', '$checkIn', '$checkOut', $totalHarga)";

    if (mysqli_query($koneksi, $sql)) {
        kirimRespon(true, 'Booking pet hotel berhasil ditambahkan', ['id_pethotel' => mysqli_insert_id($koneksi)]);
    } else {
        kirimRespon(false, 'Gagal menambahkan: ' . mysqli_error($koneksi));
    }
}
