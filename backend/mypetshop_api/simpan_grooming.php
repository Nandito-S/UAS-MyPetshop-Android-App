<?php
require 'koneksi.php';
require 'pelanggan_helper.php';


if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    kirimRespon(false, 'Method tidak diizinkan, gunakan POST');
}

$idGrooming    = (int) ($_POST['id_grooming'] ?? 0);
$namaPelanggan = trim($_POST['nama_pelanggan'] ?? '');
$idUser        = (int) ($_POST['id_user'] ?? 0);
$jenisHewan    = mysqli_real_escape_string($koneksi, $_POST['jenis_hewan'] ?? '');
$jumlahHewan   = (int) ($_POST['jumlah_hewan'] ?? 1);
$jenisLayanan  = mysqli_real_escape_string($koneksi, $_POST['jenis_layanan'] ?? '');
$statusAntrian = mysqli_real_escape_string($koneksi, $_POST['status_antrian'] ?? 'Menunggu');

if ($namaPelanggan === '' || $idUser <= 0 || $jenisHewan === '' || $jenisLayanan === '') {
    kirimRespon(false, 'Data tidak lengkap atau tidak valid');
}

$idPelanggan = cariAtauBuatPelanggan($koneksi, $namaPelanggan);

if ($idGrooming > 0) {

    $sql = "UPDATE transaksi_grooming SET
                id_pelanggan = $idPelanggan,
                jenis_hewan = '$jenisHewan',
                jumlah_hewan = $jumlahHewan,
                jenis_layanan = '$jenisLayanan',
                status_antrian = '$statusAntrian'
            WHERE id_grooming = $idGrooming";

    if (mysqli_query($koneksi, $sql)) {
        kirimRespon(true, 'Antrean grooming berhasil diperbarui');
    } else {
        kirimRespon(false, 'Gagal memperbarui: ' . mysqli_error($koneksi));
    }
} else {
    
    $sql = "INSERT INTO transaksi_grooming (id_pelanggan, id_user, jenis_hewan, jumlah_hewan, jenis_layanan, status_antrian)
            VALUES ($idPelanggan, $idUser, '$jenisHewan', $jumlahHewan, '$jenisLayanan', '$statusAntrian')";

    if (mysqli_query($koneksi, $sql)) {
        kirimRespon(true, 'Antrean grooming berhasil ditambahkan', ['id_grooming' => mysqli_insert_id($koneksi)]);
    } else {
        kirimRespon(false, 'Gagal menambahkan: ' . mysqli_error($koneksi));
    }
}
