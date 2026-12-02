import React, { useEffect, useState } from 'react'
import './index.css'
import '../../../styles/App.css'

import { imageCheck, videoCheck } from '../../utils'

const Marquee = ({ items, type, scrollDirection }) => {
    const [currentIndex, setCurrentIndex] = useState(0)
    const [mainItemElement, setMainItemElement] = useState(<></>)
    useEffect(() => {
        if (imageCheck(items[currentIndex])) {
            setMainItemElement(
                <img
                    className={`main-element-media-${scrollDirection}`}
                    src={items[currentIndex]}
                />,
            )
        } else {
            const videoCheckResults = videoCheck(items[currentIndex])
            if (videoCheckResults.isVideo) {
                setMainItemElement(
                    <video
                        className={`main-element-media-${scrollDirection}`}
                        controls
                        autoPlay
                        muted
                    >
                        <source
                            src={items[currentIndex]}
                            type={`video/${videoCheckResults.format}`}
                        />
                        Your browser does not support HTML video.
                    </video>,
                )
            }
        }
    }, [currentIndex])
    const [elementToReturn, setElementToReturn] = useState(<></>)
    useEffect(() => {
        switch (type) {
            case 'media':
                switch (scrollDirection) {
                    case 'vertical':
                        setElementToReturn(
                            <div className="container-media-vertical">
                                <div className="main-element-media-container-vertical">
                                    {mainItemElement}
                                </div>
                                <div>
                                    {' '}
                                    <div className="side-elements-media-container-vertical">
                                        {items.map((item, index) => {
                                            let element = <></>
                                            if (imageCheck(item)) {
                                                element = (
                                                    <>
                                                        <img
                                                            className="side-element-media-vertical"
                                                            src={item}
                                                            onClick={() => setCurrentIndex(index)}
                                                        />
                                                        <br />
                                                    </>
                                                )
                                            } else {
                                                const videoCheckResults = videoCheck(item)
                                                if (videoCheckResults.isVideo) {
                                                    element = (
                                                        <>
                                                            <video
                                                                className="side-element-media-vertical"
                                                                controls
                                                                preload="metadata"
                                                                onClick={() =>
                                                                    setCurrentIndex(index)
                                                                }
                                                            >
                                                                <source
                                                                    src={item}
                                                                    type={`video/${videoCheckResults.format}`}
                                                                />
                                                                Your browser does not support HTML
                                                                video.
                                                            </video>
                                                            <br />
                                                        </>
                                                    )
                                                }
                                            }
                                            return element
                                        })}
                                    </div>
                                </div>
                            </div>,
                        )
                        break
                    case 'horizontal':
                    default:
                        setElementToReturn(
                            <div className="container-media-horizontal">
                                <div className="main-element-media-container-horizontal">
                                    {mainItemElement}
                                </div>
                                <br />
                                <div>
                                    <div className="side-elements-media-container-horizontal">
                                        {items.map((item, index) => {
                                            let element = <></>
                                            if (imageCheck(item)) {
                                                element = (
                                                    <div
                                                        onClick={() => setCurrentIndex(index)}
                                                        style={{ margin: '0px', padding: '0px' }}
                                                    >
                                                        <img
                                                            className="side-element-media-horizontal"
                                                            src={item}
                                                            onClick={() => setCurrentIndex(index)}
                                                        />
                                                    </div>
                                                )
                                            } else {
                                                const videoCheckResults = videoCheck(item)
                                                if (videoCheckResults.isVideo) {
                                                    element = (
                                                        <div
                                                            onClick={() => setCurrentIndex(index)}
                                                            style={{
                                                                margin: '0px',
                                                                padding: '0px',
                                                            }}
                                                        >
                                                            <video
                                                                className="side-element-media-horizontal"
                                                                controls
                                                                preload="metadata"
                                                            >
                                                                <source
                                                                    src={item}
                                                                    type={`video/${videoCheckResults.format}`}
                                                                />
                                                                Your browser does not support HTML
                                                                video.
                                                            </video>
                                                        </div>
                                                    )
                                                }
                                            }
                                            return element
                                        })}
                                    </div>
                                </div>
                            </div>,
                        )
                        break
                }
                break
            case 'text':
                setElementToReturn(
                    <>
                        {items.map(item => {
                            ;<>
                                <div>{item}</div>
                            </>
                        })}
                    </>,
                )
                break
            default:
                setElementToReturn(<>No content</>)
                break
        }
    }, [mainItemElement, items, type, scrollDirection])
    return elementToReturn
}

export default Marquee
