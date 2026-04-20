package com.subhan.shairoshairi.data

import com.subhan.shairoshairi.model.Book
import com.subhan.shairoshairi.model.Poet
import com.subhan.shairoshairi.model.Poetry

object SampleData {
    val poets = listOf(
        Poet(
            id = "1",
            name = "Allama Iqbal",
            imageUrl = "https://example.com/iqbal.jpg",
            description = "The National Poet of Pakistan, known for his philosophical and political work.",
            books = listOf(
                Book(
                    id = "b1",
                    title = "Bang-e-Dra",
                    poetId = "1",
                    poetName = "Allama Iqbal",
                    poetries = listOf(
                        Poetry(
                            id = "p1",
                            title = "Sitaron Se Aage",
                            content = "سِتاروں سے آگے جہاں اور بھی ہیں\nابھی عشق کے امتحاں اور بھی ہیں",
                            bookId = "b1"
                        ),
                        Poetry(
                            id = "p2",
                            title = "Khudi",
                            content = "خودی کو کر بلند اتنا کہ ہر تقدیر سے پہلے\nخدا بندے سے خود پوچھے بتا تیری رضا کیا ہے",
                            bookId = "b1"
                        )
                    )
                ),
                Book(
                    id = "b2",
                    title = "Bal-e-Jibril",
                    poetId = "1",
                    poetName = "Allama Iqbal"
                )
            )
        ),
        Poet(
            id = "2",
            name = "Mirza Ghalib",
            imageUrl = "https://example.com/ghalib.jpg",
            description = "Mirza Asadullah Khan Ghalib was a prominent Urdu and Persian poet during the last years of the Mughal Empire.",
            books = listOf(
                Book(
                    id = "b3",
                    title = "Diwan-e-Ghalib",
                    poetId = "2",
                    poetName = "Mirza Ghalib",
                    poetries = listOf(
                        Poetry(
                            id = "p3",
                            title = "Dil-e-Nadaan",
                            content = "دلِ ناداں تجھے ہوا کیا ہے\nآخر اس درد کی دوا کیا ہے",
                            bookId = "b3"
                        ),
                        Poetry(
                            id = "p4",
                            title = "Hazaaron Khwahishen",
                            content = "ہزاروں خواہشیں ایسی کہ ہر خواہش پہ دم نکلے\nبہت نکلے مرے ارماں لیکن پھر بھی کم نکلے",
                            bookId = "b3"
                        )
                    )
                )
            )
        ),
        Poet(
            id = "3",
            name = "Mir Taqi Mir",
            imageUrl = "https://example.com/meer.jpg",
            description = "Mir Taqi Mir was the leading Urdu poet of the 18th century, and one of the pioneers who gave shape to the Urdu language itself.",
            books = listOf(
                Book(
                    id = "b4",
                    title = "Diwan-e-Meer",
                    poetId = "3",
                    poetName = "Mir Taqi Mir",
                    poetries = listOf(
                        Poetry(
                            id = "p5",
                            title = "Hasti Apni",
                            content = "ہستی اپنی حباب کی سی ہے\nیہ نمائش سراب کی سی ہے",
                            bookId = "b4"
                        )
                    )
                )
            )
        ),
        Poet(
            id = "4",
            name = "Daya Shankar Naseem",
            imageUrl = "https://example.com/naseem.jpg",
            description = "Pandit Daya Shankar Naseem was a classical Urdu poet and author of the famous masnavi Gulzar-e-Naseem.",
            books = listOf(
                Book(
                    id = "b5",
                    title = "Gulzar-e-Naseem",
                    poetId = "4",
                    poetName = "Daya Shankar Naseem",
                    poetries = listOf(
                        Poetry(
                            id = "p6",
                            title = "Masnavi",
                            content = "گلزارِ نسیم ایک مشہور مثنوی ہے جو پنڈت دیا شنکر نسیم نے لکھی۔",
                            bookId = "b5"
                        )
                    )
                )
            )
        ),
        Poet(
            id = "5",
            name = "Khwaja Haider Ali Aatish",
            imageUrl = "https://example.com/aatish.jpg",
            description = "Khwaja Haider Ali Aatish was an Urdu poet from Lucknow. He belonged to the Lucknow School of Urdu poetry.",
            books = listOf(
                Book(
                    id = "b6",
                    title = "Kulliyat-e-Aatish",
                    poetId = "5",
                    poetName = "Khwaja Haider Ali Aatish",
                    poetries = listOf(
                        Poetry(
                            id = "p7",
                            title = "Ghazal",
                            content = "زمینِ چمن گل کھلاتی ہے کیا کیا\nبدلتا ہے رنگ آسماں کیسے کیسے",
                            bookId = "b6"
                        )
                    )
                )
            )
        )
    )
}
