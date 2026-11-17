import React, { useEffect, useState } from 'react'
import { isUndefined } from 'lodash'
import { DEVELOPMENT } from '../../../shared/constants'
const FinalizeAndSubmit = props => {
    const { payload, franchise } = props
    const [dateString, setDateString] = useState('')
    useEffect(() => {
        const date = new Date(payload.releaseDate)
        const year = date.getUTCFullYear()
        const month = date.getUTCMonth() + 1
        const day = date.getUTCDate()
        setDateString(
            `${year}-${(month.length < 10 && '0') || ''}${month}-${(day.length < 10 && '0') || ''}${day}`,
        )
    }, [])
    return (
        <>
            <div>
                <h1>Review</h1>
                <h2>Franchise</h2>
                <p>{franchise}</p>
                <h2>Title</h2>
                <p>{payload.productName}</p>
                <h2>Description</h2>
                <p>{payload.description}</p>
                <h2>Price</h2>
                <p>{payload.price}</p>
                <h2>Release now?</h2>
                <p>{(payload.releaseState === DEVELOPMENT && 'No') || 'Yes'}</p>
                {(payload.releaseState === DEVELOPMENT && (
                    <>
                        <h2>Release date</h2>
                        <p>{(payload.releaseDate !== 0 && dateString) || 'Not Scheduled'}</p>
                    </>
                )) || <></>}
            </div>
        </>
    )
}
export default FinalizeAndSubmit
