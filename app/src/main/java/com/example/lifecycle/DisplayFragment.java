package com.example.lifecycle;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DisplayFragment extends Fragment {
    private TextView textView;
    private Button sendDataButton;
    private OnDisplayFragmentInteractionListener mListener;

    public interface OnDisplayFragmentInteractionListener {
        void onSendDataBack(String data);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnDisplayFragmentInteractionListener) {
            mListener = (OnDisplayFragmentInteractionListener) context;
        } else {
            throw new RuntimeException(context.toString()
                    + " must implement OnDisplayFragmentInteractionListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_display, container, false);
        textView = view.findViewById(R.id.textView);
        sendDataButton = view.findViewById(R.id.sendDataButton);

        sendDataButton.setOnClickListener(v -> {
            // Define what data to send back. For example, a fixed string.
            mListener.onSendDataBack("Hello from DisplayFragment");
        });

        return view;
    }

    public void updateText(String data) {
        if (textView != null) {
            textView.setText(data);
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        mListener = null;
    }
}
