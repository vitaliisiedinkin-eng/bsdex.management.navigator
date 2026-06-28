package bsdex.management.navigator.ui.composable.screen.checkout

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import bsdex.management.navigator.data.entity.BookingEntity

@Composable
fun CheckoutDialog(
    booking: BookingEntity,
    onConfirm: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onConfirm,
        title = {
            Text(text = "Booking confirmed")
        },
        text = {
            Text(
                text = "Session #${booking.bookingNumber} is reserved. Your consultant will wait for you in the online conference or at the BSDEX LTD office at the appointed time.",
                style = MaterialTheme.typography.bodyMedium,
            )
        },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text(text = "View bookings")
            }
        },
    )
}
