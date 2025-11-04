package compose.actions

import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.R
import coil.compose.rememberAsyncImagePainter
import androidx.core.net.toUri


@Composable
fun AttachmentSectionUI(
    imageUris: SnapshotStateList<Uri>,
    onCameraClick: () -> Unit,
    onGalleryClick: () -> Unit,
    onVideoClick: () -> Unit = {},
    onAddClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 12.dp)
    ) {
        // --- Title Row (Attachment + Count + Add Button)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Attachment",
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF344054),
                    fontSize = 13.sp
                )

                if (imageUris.isNotEmpty()) {
                    Text(
                        text = " (${imageUris.size})",
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF344054),
                        fontSize = 13.sp,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            // --- Add Button (+)
            Icon(
                painter = painterResource(id = R.drawable.plus),
                contentDescription = "Add",
                tint = Color.White,
                modifier = Modifier.size(14.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = "Add",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            }
        //}

        // --- Row for Camera / Gallery / Video Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, bottom = 8.dp), //  more vertical space
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DashedAttachmentButton(
                icon = R.drawable.cameraissue,
                label = "Camera",
                onClick = onCameraClick
            )
            Spacer(modifier = Modifier.width(8.dp))

            DashedAttachmentButton(
                icon = R.drawable.imagesquare,
                label = "From phone",
                onClick = onGalleryClick
            )
            Spacer(modifier = Modifier.width(8.dp))

            // Optional video (hidden by default)
            DashedAttachmentButton(
                icon = R.drawable.play_rectangle,
                label = "Video",
                onClick = onVideoClick,
               // visible = false
            )
        }

        // --- Image Preview Row (like RecyclerView horizontal)
        if (imageUris.isNotEmpty()) {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .background(Color(0xFFF5F5F5))
                    .clip(RoundedCornerShape(6.dp)),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(imageUris.size) { uri ->
                    Image(
                        painter = rememberAsyncImagePainter(uri),
                        contentDescription = "Attached image",
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .border(1.dp, Color.Gray, RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
      }
  }

@Composable
fun DashedAttachmentButton(
    @DrawableRes icon: Int,
    label: String,
    onClick: () -> Unit,
    visible: Boolean = true
) {
    if (!visible) return

    Row(
        modifier = Modifier
            .border(1.dp, Color(0xFFCCCCCC), RoundedCornerShape(8.dp))
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            tint = Color.Unspecified
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color(0xFF344054),
            fontFamily = FontFamily.SansSerif
        )
    }
}

@Preview(showBackground = true, showSystemUi = true, name = "Attachment Section Preview")
@Composable
fun PreviewAttachmentSectionUI() {
    //val mockImages = remember { mutableStateListOf<Uri>() } // empty mock image list
    val mockImages = remember {
        mutableStateListOf(
            "android.resource://com.example.app/drawable/sample1".toUri(),
            "android.resource://com.example.app/drawable/sample2".toUri(),
            "android.resource://com.example.app/drawable/sample3".toUri(),
            "android.resource://com.example.app/drawable/sample3".toUri(),
            "android.resource://com.example.app/drawable/sample3".toUri()
        )
    }

    MaterialTheme {
        Surface(color = Color(0xFFF5F5F5)) {
            AttachmentSectionUI(
                imageUris = mockImages,
                onCameraClick = { println("📷 Camera clicked") },
                onGalleryClick = { println("🖼️ Gallery clicked") },
                onVideoClick = { println("🎥Video clicked")},
                onAddClick = { println("➕ Add clicked") }
            )}}}
