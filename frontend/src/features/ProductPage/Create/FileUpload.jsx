import React from 'react'
import { isUndefined } from 'lodash'

import { FileInput } from '../../../shared/components'
import { imageCheck, videoCheck, splitMediaFiles } from '../../../shared/utils'

const FileUpload = props => {
    const {
        payload,
        setPayload,
        errors,
        setErrors,
        file,
        setFile,
        thumbnailFile,
        setThumbnailFile,
        assetFiles,
        setAssetFiles,
    } = props
    return (
        <>
            <h1>Upload product files</h1>
            <h2>Core files here</h2>
            <FileInput
                id="core-files"
                multiple={false}
                value={(file && [file]) || []}
                onChange={event => {
                    const file = event.target.files[0]
                    setErrors({
                        ...errors,
                        pageTwo: {
                            ...errors.pageTwo,
                            file: isUndefined(file),
                        },
                    })
                    setFile(file)
                }}
                onFileRemove={file => {
                    setFile(undefined)
                }}
            />
            <h2>Thumbnail</h2>
            <FileInput
                id="thumbnail"
                multiple={false}
                value={(thumbnailFile && [thumbnailFile]) || []}
                onChange={event => {
                    const thumbnailFile = event.target.files[0]
                    setErrors({
                        ...errors,
                        pageTwo: {
                            ...errors.pageTwo,
                            thumbnailFile: isUndefined(thumbnailFile),
                        },
                    })
                    setThumbnailFile(thumbnailFile)
                }}
                onFileRemove={file => {
                    setThumbnailFile(undefined)
                }}
            />
            <h2>Additional videos and images</h2>
            <FileInput
                id="assets"
                multiple={true}
                value={assetFiles}
                onChange={event => {
                    let assetFiles = Array.from(event.target.files)
                    const fileCheckResults =
                        isUndefined(assetFiles) ||
                        assetFiles.length === 0 ||
                        assetFiles.some(
                            file => !imageCheck(file.name) && !videoCheck(file.name).isVideo,
                        )
                    setErrors({
                        ...errors,
                        pageTwo: {
                            ...errors.pageTwo,
                            assetFiles: fileCheckResults,
                        },
                    })
                    if (!fileCheckResults) {
                        const { videoFiles, imageFiles } = splitMediaFiles(assetFiles)
                        assetFiles = [...videoFiles, ...imageFiles]
                    }
                    setAssetFiles(assetFiles)
                }}
                onFileRemove={file => {
                    const newFiles = [...assetFiles]
                    newFiles.splice(
                        newFiles.findIndex(existingFile => existingFile.name === file.name),
                        1,
                    )
                    setAssetFiles(newFiles)
                }}
            />
        </>
    )
}
export default FileUpload
