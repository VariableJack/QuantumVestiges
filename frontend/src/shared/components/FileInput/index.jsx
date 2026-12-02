import React from 'react'
import './index.css'
const FileInput = props => {
    const { id, multiple, value, onChange, onFileRemove } = props

    return (
        <div>
            <input
                id={`${id}-file-upload`}
                className="file_input"
                aria-label="Choose file"
                type="file"
                multiple={multiple}
                onChange={onChange}
            />
            <button
                className="file_upload_button"
                tabIndex="-1"
                onClick={() => {
                    document.getElementById(`${id}-file-upload`).click()
                }}
            >
                <div className="icon-container">
                    <div className="icon">
                        <svg
                            viewBox="0 0 16 16"
                            xmlns="http://www.w3.org/2000/svg"
                            focusable="false"
                            ariaHidden="true"
                        >
                            <path d="M1 1h14" stroke="black" stroke-width="2" fill="none"></path>
                            <path
                                d="M13 10 8 5l-5 5M8 6v9"
                                stroke="black"
                                stroke-width="2"
                                fill="none"
                            ></path>
                        </svg>
                    </div>
                    <div className="not-icon">Choose file</div>
                </div>
            </button>
            <table>
                <tbody>
                    <tr>
                        <td>File Name</td>
                        <td>File Size</td>
                        <td className="file-remove-column">Remove file?</td>
                    </tr>
                    {((!value || !value.length) && (
                        <tr>
                            <td colspan={3}>No files</td>
                        </tr>
                    )) ||
                        value.map(file => {
                            return (
                                <tr>
                                    <td>{file.name}</td>
                                    <td>{file.size / 1000} KB</td>
                                    <td className="file-remove-column">
                                        <button
                                            onClick={() => {
                                                onFileRemove(file)
                                            }}
                                        >
                                            Remove file
                                        </button>
                                    </td>
                                </tr>
                            )
                        })}
                </tbody>
            </table>
        </div>
    )
}

export default FileInput
