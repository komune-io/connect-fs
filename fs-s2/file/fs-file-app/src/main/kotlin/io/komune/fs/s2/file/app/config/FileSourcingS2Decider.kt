package io.komune.fs.s2.file.app.config

import io.komune.fs.s2.file.app.entity.FileEntity
import io.komune.fs.s2.file.domain.automate.FileId
import io.komune.fs.s2.file.domain.automate.FileState
import io.komune.fs.s2.file.domain.features.command.FileEvent
import org.springframework.stereotype.Service
import s2.spring.automate.sourcing.S2AutomateDeciderSpring

@Service
class FileSourcingS2Decider: S2AutomateDeciderSpring<FileEntity, FileState, FileEvent, FileId>()
