import React, { useEffect, useState } from 'react'
import { useDispatch, useSelector } from 'react-redux'
import { get } from 'lodash'

import { useCreateFranchiseMutation } from '../../../redux/api/mediaEndpoints'
import {
    addSuccessMessage,
    addInfoMessage,
    removeInfoMessage,
    addErrorMessage,
} from '../../../redux/api/globalSlice'
import { ACCOUNT_MESSAGE_TYPES, ACCOUNT_MESSAGES } from '../../../shared/constants'
import { createFlashbarMessages } from '../../../shared/utils'

import '../../../styles/App.css'

const FranchisePageCreate = () => {
    const dispatch = useDispatch()
    const { username, group } = useSelector(state => state.userReducer)
    const [
        triggerCreateFranchise,
        {
            isLoading: createFranchiseIsLoading,
            isError: createFranchiseIsError,
            error: createFranchiseError,
            isSuccess: createFranchiseIsSuccess,
        },
    ] = useCreateFranchiseMutation()
    const [payload, setPayload] = useState({
        franchise: '',
        description: '',
    })
    const [errors, setErrors] = useState({
        franchiseName: false,
        description: false,
    })

    const isLoadingArray = [
        {
            isLoading: createFranchiseIsLoading,
            title: 'Creating franchise',
            description: 'Please wait as the system finalizes the franchise',
            id: 'createFranchise',
        },
    ]
    const isErrorArray = [
        {
            isError: createFranchiseIsError,
            title: 'Failed to finalize franchise',
            error: createFranchiseError,
            id: 'createFranchiseError',
        },
    ]
    const isSuccessArray = [
        {
            isSuccess: createFranchiseIsSuccess,
            title: 'Successfully finalized franchise',
            description: 'Franchise has been successfully created',
            id: 'createFranchiseSuccess',
        },
    ]
    createFlashbarMessages({
        isLoadingArray,
        isErrorArray,
        isSuccessArray,
        dispatch,
    })

    const createFranchise = async input => {
        try {
            const response = await triggerCreateFranchise(input).unwrap()
            window.location.href = `/franchise?franchiseId=${response.franchiseId}`
        } catch (e) {}
    }
    return (
        (group !== 'admin' && (
            <div>
                <h1>Unauthorized</h1>
            </div>
        )) || (
            <>
                <h1>Create Franchise</h1>
                <h2>Franchise Name</h2>
                <input
                    className={`${(errors.franchiseName && 'error-text') || 'no-error-text'}`}
                    value={payload.franchiseName}
                    onChange={event => {
                        const newFranchiseName = event.nativeEvent.srcElement.value
                        setPayload({
                            ...payload,
                            franchiseName: newFranchiseName,
                        })
                        setErrors({
                            ...errors,
                            franchiseName: newFranchiseName.length === 0,
                        })
                    }}
                    placeholder={'Enter franchise name here'}
                />
                <h2>Description</h2>
                <textarea
                    className={`${(errors.description && 'error-text') || 'no-error-text'}`}
                    value={payload.description}
                    onChange={event => {
                        const newDescription = event.nativeEvent.srcElement.value
                        setPayload({
                            ...payload,
                            description: newDescription,
                        })
                        setErrors({
                            ...errors,
                            description: newDescription.length === 0,
                        })
                    }}
                    placeholder={'Enter description here'}
                />
                <div>
                    <button
                        onClick={() => {
                            setErrors({
                                franchiseName: payload.franchiseName.length === 0,
                                description: payload.description.length === 0,
                            })
                            if (payload.franchiseName && payload.description)
                                createFranchise({
                                    franchiseName: payload.franchiseName.trim(),
                                    description: payload.description.trim(),
                                })
                        }}
                    >
                        Finalize and upload
                    </button>
                </div>
            </>
        )
    )
}

export default FranchisePageCreate
