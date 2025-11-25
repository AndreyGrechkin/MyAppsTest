package com.defey.myappstest.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.defey.myappstest.R
import java.io.File
import java.security.MessageDigest
import java.util.zip.CRC32

@Composable
fun DetailAppScreen(packageName: String?, navController: NavController) {

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        val context = LocalContext.current
        val packageManager = context.packageManager
        val appInfo = packageName?.let { packageManager.getApplicationInfo(it, 0) }
        val packageInfo = packageName?.let {
            packageManager.getPackageInfo(it, 0)
        }

        Box(modifier = Modifier.padding(innerPadding)) {

            if (appInfo != null && packageInfo != null) {
                val appName = packageManager.getApplicationLabel(appInfo).toString()
                val version = packageInfo.versionName ?: "N/A"
                val apkPath = appInfo.sourceDir

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_arrow_left_24),
                            contentDescription = null,
                            modifier = Modifier
                                .padding(end = 16.dp)
                                .size(48.dp)
                                .clickable(onClick = { navController.popBackStack() })
                        )
                        Text(
                            text = "Детализация",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.Black
                        )
                    }

                    Text(
                        text = "Название: $appName",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                    Text(
                        text = "Версия: $version",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                    Text(
                        text = "Пакет: $packageName",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                    Text(
                        text = "SHA-256: ${getSha256Checksum(apkPath)}",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                    Text(
                        text = "SHA-1: ${getSha1Checksum(apkPath)}",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                    Text(
                        text = "MD5: ${getMd5Checksum(apkPath)}",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                    Text(
                        text = "Crc32: ${getCrc32Checksum(apkPath)}",
                        modifier = Modifier.padding(bottom = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = {
                        val launchIntent = packageManager.getLaunchIntentForPackage(packageName)
                        launchIntent?.let { context.startActivity(it) }
                    }) {
                        Text("Открыть приложение")
                    }
                }
            } else {
                Text("Приложение не найдено")
            }
        }
    }
}

fun getSha256Checksum(filePath: String): String {
    return calculateChecksum(filePath, "SHA-256")
}

fun getSha1Checksum(filePath: String): String {
    return calculateChecksum(filePath, "SHA-1")
}

fun getMd5Checksum(filePath: String): String {
    return calculateChecksum(filePath, "MD5")
}

private fun calculateChecksum(filePath: String, algorithm: String): String {
    val file = File(filePath)
    val digest = MessageDigest.getInstance(algorithm)
    file.inputStream().use { fis ->
        val buffer = ByteArray(1024)
        var read: Int
        while (fis.read(buffer).also { read = it } != -1) {
            digest.update(buffer, 0, read)
        }
    }
    return digest.digest().joinToString("") { "%02x".format(it) }
}

fun getCrc32Checksum(filePath: String): String {
    val file = File(filePath)
    val crc = CRC32()
    file.inputStream().use { fis ->
        val buffer = ByteArray(1024)
        var read: Int
        while (fis.read(buffer).also { read = it } != -1) {
            crc.update(buffer, 0, read)
        }
    }
    return crc.value.toString(16).padStart(8, '0')
}