import React from 'react'
import { RadioToggle } from '../'
import './index.css'

const RadioGroup = props => {
    const { options, items, selectedItem, onChange } = props
    return (
        <div>
            <table>
                <thead>
                    <tr>
                        <th>Category</th>
                        {options.map((option, index) => {
                            return (
                                <th>
                                    <b>{option.label}</b>
                                </th>
                            )
                        })}
                    </tr>
                </thead>
                <tbody>
                    {items.map(item => {
                        return (
                            <tr>
                                <td>{item.subId}</td>
                                <td className="radio-group-cell">
                                    <input
                                        type="radio"
                                        onClick={() => {
                                            if (!item.disabled) {
                                                onChange(item)
                                            }
                                        }}
                                        checked={!item.isEnabled}
                                    />
                                </td>
                                <td className="radio-group-cell">
                                    <input
                                        type="radio"
                                        onClick={() => {
                                            if (!item.disabled) {
                                                onChange(item)
                                            }
                                        }}
                                        checked={item.isEnabled}
                                    />
                                </td>
                            </tr>
                        )
                    })}
                </tbody>
            </table>
        </div>
    )
}

export default RadioGroup
