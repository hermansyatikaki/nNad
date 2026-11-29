package org.koitharu.kotatsu.history.domain

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koitharu.kotatsu.core.util.ext.printStackTraceDebug
import org.koitharu.kotatsu.core.util.ext.processLifecycleScope
import org.koitharu.kotatsu.history.data.HistoryRepository
import org.koitharu.kotatsu.parsers.model.Manga
import org.koitharu.kotatsu.parsers.util.runCatchingCancellable
import org.koitharu.kotatsu.reader.ui.ReaderState
import javax.inject.Inject

class HistoryUpdateUseCase @Inject constructor(
	private val historyRepository: HistoryRepository,
	private val saveOrder: HistorySaveOrder,
) {

	suspend operator fun invoke(manga: Manga, readerState: ReaderState, percent: Float) {
		save(saveOrder.next(), manga, readerState, percent)
	}

	private suspend fun save(sequence: Long, manga: Manga, readerState: ReaderState, percent: Float) {
		saveOrder.runIfLatest(manga.id, sequence) {
			historyRepository.addOrUpdate(
			manga = manga,
			chapterId = readerState.chapterId,
			page = readerState.page,
			scroll = readerState.scroll,
			percent = percent,
			force = false,
			)
		}
	}

	fun invokeAsync(
		manga: Manga,
		readerState: ReaderState,
		percent: Float
	): Job {
		val sequence = saveOrder.next()
		return processLifecycleScope.launch(Dispatchers.Default, CoroutineStart.ATOMIC) {
		runCatchingCancellable {
			withContext(NonCancellable) {
				save(sequence, manga, readerState, percent)
			}
		}.onFailure {
			it.printStackTraceDebug()
		}
	}
	}
}
